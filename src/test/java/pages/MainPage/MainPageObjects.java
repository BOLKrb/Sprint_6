package pages.MainPage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class MainPageObjects {

    WebDriver driver;

    public MainPageObjects(WebDriver driver) {
        this.driver = driver;
    }

    //Выпадающий список (по i-тому индексу)
    private String importantQuestionsElement = "accordion__heading-";
    private By importantQuestionsElement(int i) {
        return By.id(importantQuestionsElement + i);
    }

    //Текст в открытом выпадающем списке
    private By importantQuestionElementText = By.xpath("//p");

    //Основной текст на главной странице
    private By headerTextElement = By.className("Home_Header__iJKdX");

    //Верхняя кнопка "Заказать"
    private By upperOrderButton = By.xpath("//div[contains(@class, 'Header_Header')]//button[text()='Заказать']");

    //Центральная кнопка "Заказать"
    private By middleOrderButton = By.xpath("//div[contains(@class, 'Home_RoadMap')]//button[text()='Заказать']");

    //Получение одного из выпадающих списков (по i-тому индексу)
    public WebElement getImportantQuestionsElement(int i) {
        return driver.findElement(importantQuestionsElement(i));
    }

    //Открытие выпадающего списка
    public void openImportantQuestionText(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        js.executeScript("arguments[0].scrollIntoView(true);", element);

        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    //Проверка текста под выпадающим списком
    public String getImportantQuestionText() {
        String elementText = driver.findElement(importantQuestionElementText).getText();
        return elementText;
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
                driver.findElement(upperOrderButton).click();
                break;
            case "middle":
                JavascriptExecutor js = (JavascriptExecutor) driver;

                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

                WebElement middleButton = driver.findElement(middleOrderButton);

                js.executeScript("arguments[0].scrollIntoView(true);", middleButton);

                wait.until(ExpectedConditions.elementToBeClickable(middleButton));

                middleButton.click();
                break;
        }
    }
}