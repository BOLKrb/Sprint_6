package pages.MainPage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class MainPageObjects {

    WebDriver driver;

    public MainPageObjects(WebDriver driver) {
        this.driver = driver;
    }

    private By importantQuestionsList = By.className("accordion__item");

    private By headerTextElement = By.className("Home_Header__iJKdX");

    private By upperOrderButton = By.xpath("//div[contains(@class, 'Header_Header')]//button[text()='Заказать']");

    private By middleOrderButton = By.xpath("//div[contains(@class, 'Home_RoadMap')]//button[text()='Заказать']");

    //Получение списка всех выпадающих списков
    public List<WebElement> getImportantQuestionsList() {
        return driver.findElements(importantQuestionsList);
    }

    //Проверка, что есть текст у выпадающих списков
    public void checkImportantQuestionsTexts(List<WebElement> list) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        for (WebElement element : list) {
            js.executeScript("arguments[0].scrollIntoView(true);", element);

            wait.until(ExpectedConditions.elementToBeClickable(element));

            assertTrue(element.isDisplayed());
            element.click();

            String elementText = element.findElement(By.xpath(".//p")).getText();
            assertNotNull(elementText);
        }
    }

    //Ожидание загрузки главной страницы
    public void waitForLoadMainPage() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(headerTextElement));
    }

    //Выбор кнопки для нажатия
    public void pressOrderButton(String button) {
        switch (button) {
            case "upper":
                assertTrue(driver.findElement(upperOrderButton).isEnabled());
                driver.findElement(upperOrderButton).click();
                break;
            case "middle":
                JavascriptExecutor js = (JavascriptExecutor) driver;
                WebElement middleButton = driver.findElement(middleOrderButton);

                js.executeScript("arguments[0].scrollIntoView(true);", middleButton);

                assertTrue(driver.findElement(middleOrderButton).isEnabled());
                driver.findElement(middleOrderButton).click();
                break;
        }
    }
}