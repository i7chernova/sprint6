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
                new Object[]{0, "Сутки — 400 рублей"},
                new Object[]{1, "один заказ — один самокат"},
                new Object[]{2, "с момента, когда вы оплатите заказ курьеру"},
                new Object[]{3, "Только начиная с завтрашнего дня"},
                new Object[]{4, "Пока что нет"},
                new Object[]{5, "с полной зарядкой"},
                new Object[]{6, "Да"},
                new Object[]{7, "Да"}
        );
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}