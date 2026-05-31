package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.MainPage.MainPageObjects;
import pages.OrderPage.OrderPageObjects;

import static org.junit.jupiter.api.Assertions.*;

public class OrderScooterEndToEndPositiveTest {

    private WebDriver driver;

    @ParameterizedTest
    @CsvSource({
            "upper, Александр, Кравцов, Пушкина-Колотушкина, 88005553535, 0, 0, black, grey, Комментарий",
            "upper, Здрасте, ЗаборПокрасте, ЗдесьИТут, 88888888888, 1, 1, {null}, grey, ВотТакойВотКоммент",
            "upper, Инопланетянин, СДругойПланеты, Юпитер, 12345678999, 2, 2, black, {null}, {null}",
            "middle, Александр, Кравцов, Пушкина-Колотушкина, 88005553535, 0, 0, black, grey, Комментарий",
            "middle, Здрасте, ЗаборПокрасте, ЗдесьИТут, 88888888888, 1, 1, {null}, grey, ВотТакойВотКоммент",
            "middle, Инопланетянин, СДругойПланеты, Юпитер, 12345678999, 2, 2, black, {null}, {null}"
    })
    public void orderScooterSuccessWithButton(String button, String firstName, String lastName, String address, String phoneNumber, int i, int j, String firstColor, String secondColor, String comment){

        driver = new ChromeDriver();
        driver.get("https://qa-scooter.education-services.ru/");

        MainPageObjects mainPage = new MainPageObjects(driver);
        OrderPageObjects orderPage = new OrderPageObjects(driver);

        mainPage.waitForLoadMainPage();

        mainPage.pressOrderButton(button);

        orderPage.waitForLoadOrderPage(3);

        orderPage.setFirstName(firstName);
        orderPage.setLastName(lastName);
        orderPage.setAddress(address);
        orderPage.openMetroStationList();
        orderPage.setMetroStation(i);
        orderPage.setPhoneNumber(phoneNumber);

        orderPage.pressContinueButton();

        orderPage.setDeliveryDate();
        orderPage.setRentTime(j);
        orderPage.setScooterColor(firstColor, secondColor);
        orderPage.setComment(comment);

        orderPage.pressOrderButton();

        orderPage.waitForOrderConfirmationWindow(3);
        orderPage.pressConfirmButton();

        orderPage.waitForOrderSuccessWindow(3);
        String actualText = orderPage.getConfirmedOrderText();

        assertTrue(orderPage.getConfirmedOrderWindow().isDisplayed());
        assertEquals("Заказ оформлен", actualText, "Текст успешного заказа не совпадает");
    }

    @AfterEach
    public void teardown() {
        driver.quit();
    }
}
