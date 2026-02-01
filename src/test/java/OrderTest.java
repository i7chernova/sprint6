import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTest {

    private final WebDriver driver = new ChromeDriver();
    private final MainPage mainPage = new MainPage(driver);
    private final OrderPage orderPage = new OrderPage(driver);

    @BeforeEach
    public void setUp() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        mainPage.open();
    }

    @ParameterizedTest
    @MethodSource("orderDataProvider")
    public void testOrderScooter(String entryPoint, String name, String surname, String address,
                                 String metro, String phone, String rentalPeriod, String color, String comment) {

        // Выбираем точку входа
        if ("top".equals(entryPoint)) {
            mainPage.clickOrderButtonTop();
        } else {
            mainPage.clickOrderButtonMiddle();
        }
        // Заполняем первую форму
        orderPage.fillFirstForm(name, surname, address, metro, phone);
        // Заполняем вторую форму
        String date = orderPage.getDate();
        orderPage.fillSecondForm(date, rentalPeriod, color, comment);
        // Подтверждаем заказ
        orderPage.confirmOrder();
        // Проверяем успешное создание заказа
        assertTrue(orderPage.isSuccessModalDisplayed(), "Должно отображаться модальное окно успешного заказа");
    }

    private static Stream<Arguments> orderDataProvider() {
        return Stream.of(
                // Точка входа сверху
                Arguments.of("top",
                        "Иван", "Иванов", "аллея Витте д. 8", "Бульвар Адмирала Ушакова",
                        "89161234567", "сутки", "black", "Позвонить за час"),
                // Точка входа в середине
                Arguments.of("bottom",
                        "Петра", "Петрова", "пр. Мира, д. 1", "Проспект Мира",
                        "+79037654321", "трое суток", "grey", "позвонить за 15 минут")
        );
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}