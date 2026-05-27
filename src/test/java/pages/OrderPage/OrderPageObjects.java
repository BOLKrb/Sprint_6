package pages.OrderPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderPageObjects {

    WebDriver driver;

    public OrderPageObjects(WebDriver driver) {
        this.driver = driver;
    }

//Переменные
    //Переменные для первой части заказа

    private By orderHeader = By.xpath("//div[contains(@class, 'Order_Header')]");

    private By firstNameField = By.xpath("//input[@placeholder='* Имя']");

    private By lastNameField = By.xpath("//input[@placeholder='* Фамилия']");

    private By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");

    private By phoneNumberField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");

    private By metroStationField = By.cssSelector("input.select-search__input[placeholder='* Станция метро']");
    private By metroStationList = By.xpath("//li[@role='menuitem']");

    private By orderContinueButton = By.xpath("//div[contains(@class, 'Order_NextButton')]/button[text()='Далее']");

    //Переменные для второй части заказа

    private By timeToDeliveryField = By.xpath("//input[@placeholder='* Когда привезти самокат']");

    //Реализацию выбора даты кроме как через today реализовать я не смог (не понимаю как) и не был уверен надо ли
    private By dateToDeliveryToday = By.xpath("//div[contains(@class, 'react-datepicker__day--today')]");

    private By rentTimeField = By.xpath("//div[contains(@class, 'Dropdown-control')]");
    private By rentTimeList = By.xpath("//div[contains(@class, 'Dropdown-menu')]//div[contains(@class, 'Dropdown-option')]");

    private By scooterColorBlackCheckbox = By.id("black");
    private By scooterColorGreyCheckbox = By.id("grey");

    private By commentField = By.xpath("//input[@placeholder='Комментарий для курьера']");

    private By orderButton = By.xpath("//div[contains(@class, 'Order_Buttons')]//button[text()='Заказать']");

    //Переменные для окна подтверждения заказа

    private By confirmOrderText = By.xpath("//div[contains(@class, 'Order_ModalHeader') and text()='Хотите оформить заказ?']");

    private By confirmOrderButton = By.xpath("//div[contains(@class, 'Order_Modal')]//button[text()='Да']");

    //Переменные для окна подтвержденного(успешного) заказа

    private By confirmedOrderText = By.xpath("//div[contains(@class, 'Order_ModalHeader') and text()='Заказ оформлен']");


//Methods
    // Методы для первой части заполнения заказа

    //Ожидание загрузки страницы заказа
    public void waitForLoadOrderPage(int timeoutInSeconds) {
        new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
                .until(ExpectedConditions.visibilityOfElementLocated(orderHeader));
    }

    //Заполнение поле "Имя"
    public void setFirstName(String firstName) {
        assertTrue(driver.findElement(firstNameField).isEnabled());
        driver.findElement(firstNameField).clear();
        driver.findElement(firstNameField).sendKeys(firstName);
    }

    //Заполнение поля "Фамилия"
    public void setLastName(String lastName) {
        assertTrue(driver.findElement(lastNameField).isEnabled());
        driver.findElement(lastNameField).clear();
        driver.findElement(lastNameField).sendKeys(lastName);
    }

    //Заполнение поля "Адрес"
    public void setAddress(String address) {
        assertTrue(driver.findElement(addressField).isEnabled());
        driver.findElement(addressField).clear();
        driver.findElement(addressField).sendKeys(address);
    }

    //Заполнение поля "Номер телефона"
    public void setPhoneNumber(String phoneNumber) {
        assertTrue(driver.findElement(phoneNumberField).isEnabled());
        driver.findElement(phoneNumberField).clear();
        driver.findElement(phoneNumberField).sendKeys(phoneNumber);
    }

    //Открытие списка станций метро
    public void openMetroStationList() {
        assertTrue(driver.findElement(metroStationField).isEnabled());
        driver.findElement(metroStationField).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(metroStationList));
    }

    //Выбор станции метро (по i-тому элементу)
    public void setMetroStation(int i) {
        List<WebElement> stations = driver.findElements(metroStationList);
        assertTrue(stations.get(i).isDisplayed());
        stations.get(i).click();
    }

    //Нажатие кнопки "Далее"
    public void pressContinueButton() {
        assertTrue(driver.findElement(orderContinueButton).isEnabled());
        driver.findElement(orderContinueButton).click();
    }


    //Методы для второй части заполнения заказа


    //Выбор даты доставки (дата сегодня)
    public void setDeliveryDate() {
        assertTrue(driver.findElement(timeToDeliveryField).isEnabled());
        driver.findElement(timeToDeliveryField).click();

        assertTrue(driver.findElement(dateToDeliveryToday).isEnabled());
        driver.findElement(dateToDeliveryToday).click();
    }

    //Установка времени аренды
    public void setRentTime(int i) {
        assertTrue(driver.findElement(rentTimeField).isEnabled());
        driver.findElement(rentTimeField).click();

        assertTrue(driver.findElements(rentTimeList).get(i).isEnabled());
        driver.findElements(rentTimeList).get(i).click();
    }

    //Выбор цветов самоката
    public void setScooterColor(String firstColor, String secondColor) {
        if (firstColor != null && firstColor.equals("black")) {
            assertTrue(driver.findElement(scooterColorBlackCheckbox).isEnabled());
            driver.findElement(scooterColorBlackCheckbox).click();
        }
        if (secondColor != null && secondColor.equals("grey")) {
            assertTrue(driver.findElement(scooterColorGreyCheckbox).isEnabled());
            driver.findElement(scooterColorGreyCheckbox).click();
        }
    }

    //Добавление комментария
    public void setComment(String comment) {
        if (comment != null) {
            assertTrue(driver.findElement(commentField).isEnabled());
            driver.findElement(commentField).sendKeys(comment);
        }
    }

    //Нажатие кнопки "Заказать"
    public void pressOrderButton() {
        assertTrue(driver.findElement(orderButton).isEnabled());
        driver.findElement(orderButton).click();
    }


    //Методы для окна подтверждения заказа


    //Ожидание появления окна подтверждения заказа
    public void waitForOrderConfirmationWindow(int timeoutInSeconds) {
        new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
                .until(ExpectedConditions.visibilityOfElementLocated(confirmOrderText));
    }

    //Нажатие кнопки подтверждения заказа
    public void pressConfirmButton() {
        assertTrue(driver.findElement(confirmOrderButton).isEnabled());
        driver.findElement(confirmOrderButton).click();
    }


    //Методы для окна подтверждённого(успешного) заказа


    //Ожидание появления окна успешного заказа
    public void waitForOrderSuccessWindow(int timeoutInSeconds) {
        new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
                .until(ExpectedConditions.visibilityOfElementLocated(confirmedOrderText));
    }

    //Проверка содержимого окна успешного заказа
    public void checkConfirmedOrderText() {
        assertTrue(driver.findElement(confirmedOrderText).isDisplayed());
        String orderText = driver.findElement(confirmedOrderText).getText();
        assertNotNull(orderText);
    }
}
