package pages.OrderPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class OrderPageObjects {

    WebDriver driver;

    public OrderPageObjects(WebDriver driver) {
        this.driver = driver;
    }

//Переменные
    //Переменные для первой части заказа

    // Поле с заголовком
    private By orderHeader = By.xpath("//div[contains(@class, 'Order_Header')]");

    // Поле "Имя"
    private By firstNameField = By.xpath("//input[@placeholder='* Имя']");

    // Поле "Фамилия"
    private By lastNameField = By.xpath("//input[@placeholder='* Фамилия']");

    // Поле "Телефон"
    private By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");

    // Поле "Станция метро"
    private By phoneNumberField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");

    // Поле "Станция метро"
    private By metroStationField = By.cssSelector("input.select-search__input[placeholder='* Станция метро']");
    // Список станций метро
    private By metroStationList = By.xpath("//li[@role='menuitem']");

    // Кнопка "Далее"
    private By orderContinueButton = By.xpath("//div[contains(@class, 'Order_NextButton')]/button[text()='Далее']");

    //Переменные для второй части заказа

    // Поле "Когда привезти самокат"
    private By timeToDeliveryField = By.xpath("//input[@placeholder='* Когда привезти самокат']");

    // Выбор сегодняшней даты в календаре. Реализацию выбора даты кроме как через today реализовать я не смог (не понимаю как) и не был уверен надо ли
    private By dateToDeliveryToday = By.xpath("//div[contains(@class, 'react-datepicker__day--today')]");

    // Поле "Срок аренды"
    private By rentTimeField = By.xpath("//div[contains(@class, 'Dropdown-control')]");
    // Список возможных скоров аренды
    private By rentTimeList = By.xpath("//div[contains(@class, 'Dropdown-menu')]//div[contains(@class, 'Dropdown-option')]");

    // Чекбокс выбора цвета с черным цветом
    private By scooterColorBlackCheckbox = By.id("black");
    // Чекбокс выбора цвета с серым цветом
    private By scooterColorGreyCheckbox = By.id("grey");

    // Поле "Комментарий"
    private By commentField = By.xpath("//input[@placeholder='Комментарий для курьера']");

    // Кнопка "Заказать"
    private By orderButton = By.xpath("//div[contains(@class, 'Order_Buttons')]//button[text()='Заказать']");

    //Переменные для окна подтверждения заказа

    // Текст окна подтверждения заказа
    private By confirmOrderText = By.xpath("//div[contains(@class, 'Order_ModalHeader') and text()='Хотите оформить заказ?']");

    // Кнопка "Да" для подтверждения заказа
    private By confirmOrderButton = By.xpath("//div[contains(@class, 'Order_Modal')]//button[text()='Да']");

    //Переменные для окна подтвержденного(успешного) заказа

    // Окно подтвреждённого заказа
    private By confirmedOrderWindow = By.xpath("//div[contains(@class, 'Order_Modal__YZ-d3')]");

    // Текст окна подтверждённого заказа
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
        driver.findElement(firstNameField).clear();
        driver.findElement(firstNameField).sendKeys(firstName);
    }

    //Заполнение поля "Фамилия"
    public void setLastName(String lastName) {
        driver.findElement(lastNameField).clear();
        driver.findElement(lastNameField).sendKeys(lastName);
    }

    //Заполнение поля "Адрес"
    public void setAddress(String address) {
        driver.findElement(addressField).clear();
        driver.findElement(addressField).sendKeys(address);
    }

    //Заполнение поля "Номер телефона"
    public void setPhoneNumber(String phoneNumber) {
        driver.findElement(phoneNumberField).clear();
        driver.findElement(phoneNumberField).sendKeys(phoneNumber);
    }

    //Открытие списка станций метро
    public void openMetroStationList() {
        driver.findElement(metroStationField).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(metroStationList));
    }

    //Выбор станции метро (по i-тому элементу)
    public void setMetroStation(int i) {
        List<WebElement> stations = driver.findElements(metroStationList);
        stations.get(i).click();
    }

    //Нажатие кнопки "Далее"
    public void pressContinueButton() {
        driver.findElement(orderContinueButton).click();
    }


    //Методы для второй части заполнения заказа


    //Выбор даты доставки (дата сегодня)
    public void setDeliveryDate() {
        driver.findElement(timeToDeliveryField).click();

        driver.findElement(dateToDeliveryToday).click();
    }

    //Установка времени аренды
    public void setRentTime(int i) {
        driver.findElement(rentTimeField).click();

        driver.findElements(rentTimeList).get(i).click();
    }

    //Выбор цветов самоката
    public void setScooterColor(String firstColor, String secondColor) {
        if (firstColor != null && firstColor.equals("black")) {
            driver.findElement(scooterColorBlackCheckbox).click();
        }
        if (secondColor != null && secondColor.equals("grey")) {
            driver.findElement(scooterColorGreyCheckbox).click();
        }
    }

    //Добавление комментария
    public void setComment(String comment) {
        if (comment != null) {
            driver.findElement(commentField).sendKeys(comment);
        }
    }

    //Нажатие кнопки "Заказать"
    public void pressOrderButton() {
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
        driver.findElement(confirmOrderButton).click();
    }


    //Методы для окна подтверждённого(успешного) заказа


    //Ожидание появления окна успешного заказа
    public void waitForOrderSuccessWindow(int timeoutInSeconds) {
        new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
                .until(ExpectedConditions.visibilityOfElementLocated(confirmedOrderText));
    }

    //Проверка содержимого окна успешного заказа
    public String getConfirmedOrderText() {
        String orderText = driver.findElement(confirmedOrderText).getText();
        return orderText.split("\n")[0];
    }

    public WebElement getConfirmedOrderWindow() {
        return driver.findElement(confirmedOrderWindow);
    }
}
