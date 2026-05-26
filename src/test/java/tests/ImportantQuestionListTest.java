package tests;

import org.junit.jupiter.api.AfterEach;
import pages.MainPage.MainPageObjects;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


import java.util.List;


public class ImportantQuestionListTest {

    private WebDriver driver;

    @Test
    public void importantQuestionTextCheck() {

        driver = new ChromeDriver();
        driver.get("https://qa-scooter.education-services.ru/");

        MainPageObjects mainPage = new MainPageObjects(driver);

        mainPage.waitForLoadMainPage();

        List<WebElement> list = mainPage.getImportantQuestionsList();

        mainPage.checkImportantQuestionsTexts(list);
    }

    @AfterEach
    public void teardown() {
        driver.quit();
    }
}
