import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class OrderPage extends BasePage {

    public OrderPage(WebDriver driver) {
        super(driver);
    }

    private By nameField = By.xpath(".//input[@placeholder='* Имя']");
    private By surnameField = By.xpath(".//input[@placeholder='* Фамилия']");
    private By addressField = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    private By metroField = By.xpath(".//input[@placeholder='* Станция метро']");
    private By metroDropdown = By.className("select-search__options");

    private By metroOption(String station) {
        return By.xpath(".//div[@class='select-search__select']//*[text()='" + station + "']");
    }

    private By phoneField = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    private By nextButton = By.xpath(".//button[text()='Далее']");
    private By dateField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    private By rentalPeriodField = By.className("Dropdown-placeholder");

    private By rentalPeriodOption(String period) {
        return By.xpath(".//div[@class='Dropdown-menu']//*[text()='" + period + "']");
    }

    private By blackColorCheckbox = By.id("black");
    private By greyColorCheckbox = By.id("grey");
    private By commentField = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    private By orderButton = By.xpath(".//button[text()='Заказать' and @class='Button_Button__ra12g Button_Middle__1CSJM']");
    private By confirmModal = By.className("Order_Buttons__1xGrp"); // ("Order_ModalHeader__3FDaJ");  // ("Order_Modal__YZ-d3");
    private By confirmButton = By.xpath(".//button[text()='Да' and @class='Button_Button__ra12g Button_Middle__1CSJM']");
    private By successModal = By.className("Order_ModalHeader__3FDaJ");
    // Текст подтверждения заказа
    private By successText = By.xpath(".//div[contains(@class, 'Order_ModalHeader__3FDaJ') and text()='Заказ оформлен']");

    // заполнение первой формы заказа
    public void fillFirstForm(String name, String surname, String address, String metroStation, String phone) {
        //заполняем поля формы заказа. 1 форма
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(surnameField).sendKeys(surname);
        driver.findElement(addressField).sendKeys(address);
        driver.findElement(metroField).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(metroDropdown));
        WebElement metro = driver.findElement(metroOption(metroStation));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", metro);
        metro.click();
        driver.findElement(phoneField).sendKeys(phone);
        driver.findElement(nextButton).click();

        // Ждем появления 2 формы
        wait.until(ExpectedConditions.visibilityOfElementLocated(dateField));
    }

    // заполнение второй формы заказа
    public void fillSecondForm(String date, String rentalPeriod, String color, String comment) {
        driver.findElement(dateField).sendKeys(date);
        driver.findElement(dateField).sendKeys(Keys.ENTER);
        driver.findElement(rentalPeriodField).click();
        driver.findElement(rentalPeriodOption(rentalPeriod)).click();

        if ("black".equals(color)) {
            driver.findElement(blackColorCheckbox).click();
        } else if ("grey".equals(color)) {
            driver.findElement(greyColorCheckbox).click();
        }

        driver.findElement(commentField).sendKeys(comment);
        driver.findElement(orderButton).click();
    }

    public void confirmOrder() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmModal));
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmButton)).isEnabled();
        wait.until(ExpectedConditions.elementToBeClickable(confirmButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(successModal)).isDisplayed();
    }

    public boolean isSuccessModalDisplayed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(successModal)).isDisplayed();
        driver.findElement(successText).isDisplayed();
        return true;
    }

    public String getSuccessText() {
        return driver.findElement(successText).getText();
    }

    // Генерация даты
    public String getDate() {
        return LocalDate.now().plusDays(3).format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }
}