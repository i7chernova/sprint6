import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class FaqTest {
    private final WebDriver driver = new ChromeDriver();;
    private final MainPage mainPage = new MainPage(driver);

    @BeforeEach
    public void setUp() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        mainPage.open();
    }

    @ParameterizedTest
    @MethodSource("faqDataProvider")
    public void testFaqAccordion(int questionIndex, String expectedAnswerContains) {
        // Нажимаем на вопрос
        mainPage.clickFaqQuestion(questionIndex);
        // Получаем текст ответа
        String answerText = mainPage.getFaqAnswerText(questionIndex);
        // Проверяем, что ответ отображается
        assertTrue(mainPage.isFaqAnswerDisplayed(questionIndex), "Ответ на вопрос " + (questionIndex + 1) + " отображается");
        // Проверяем, что текст ответа содержит ожидаемые слова
        assertTrue(answerText.contains(expectedAnswerContains),
                "Ответ должен содержать: " + expectedAnswerContains);
    }

    private static Stream<Object[]> faqDataProvider() {
        return Stream.of(
                new Object[]{0, "Сутки — 400 рублей. Оплата курьеру — наличными или картой."},
                new Object[]{1, "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."},
                new Object[]{2, "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30."},
                new Object[]{3, "Только начиная с завтрашнего дня. Но скоро станем расторопнее."},
                new Object[]{4, "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010."},
                new Object[]{5, "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится."},
                new Object[]{6, "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои."},
                new Object[]{7, "Да, обязательно. Всем самокатов! И Москве, и Московской области."}
        );
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}