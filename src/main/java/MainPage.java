
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class MainPage extends BasePage {

    // Конструктор
    public MainPage(WebDriver driver) {
        super(driver);
    }

    private static final String URL = "https://qa-scooter.praktikum-services.ru/";
    private By orderButtonTop = By.xpath(".//button[@class='Button_Button__ra12g']");
    private By orderButtonMiddle = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");  //By.className("Button_Middle__1CSJM");
    // Вопросы о важном
    private List<By> faqQuestions = List.of(
            By.id("accordion__heading-0"),
            By.id("accordion__heading-1"),
            By.id("accordion__heading-2"),
            By.id("accordion__heading-3"),
            By.id("accordion__heading-4"),
            By.id("accordion__heading-5"),
            By.id("accordion__heading-6"),
            By.id("accordion__heading-7")
    );
    // Ответы на вопросы о важном
    private List<By> faqAnswers = List.of(
            By.id("accordion__panel-0"),
            By.id("accordion__panel-1"),
            By.id("accordion__panel-2"),
            By.id("accordion__panel-3"),
            By.id("accordion__panel-4"),
            By.id("accordion__panel-5"),
            By.id("accordion__panel-6"),
            By.id("accordion__panel-7")
    );
    // открытие страницы
    public void open() {
        driver.get(URL);
    }
    // Нажать Заказать в верху страницы
    public void clickOrderButtonTop() {
        driver.findElement(orderButtonTop).click();
    }
    // Нажать Заказать в середине страницы
    public void clickOrderButtonMiddle() {
        WebElement element = driver.findElement(orderButtonMiddle);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        driver.findElement(orderButtonMiddle).click();
    }
    // посмотреть вопросы о важном
    public void clickFaqQuestion(int index) {
        WebElement question = driver.findElement(faqQuestions.get(index));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", question);
        wait.until(ExpectedConditions.elementToBeClickable(question)).click();
    }
    // загрузка ответов на вопросы
    public String getFaqAnswerText(int index) {
        WebElement answer = wait.until(ExpectedConditions.visibilityOfElementLocated(faqAnswers.get(index)));
        return answer.getText();
    }
    public boolean isFaqAnswerDisplayed(int index) {
        return driver.findElement(faqAnswers.get(index)).isDisplayed();
    }
}