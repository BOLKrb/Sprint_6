package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.MainPage.MainPageObjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertNotNull;


public class ImportantQuestionListTest {

    private WebDriver driver;

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3 ,4 ,5 ,6 ,7})
    public void importantQuestingTextCheck(int i) {

        driver = new ChromeDriver();
        driver.get("https://qa-scooter.education-services.ru/");

        MainPageObjects mainPage = new MainPageObjects(driver);

        mainPage.waitForLoadMainPage();

        WebElement element = mainPage.getImportantQuestionsElement(i);

        mainPage.openImportantQuestionText(element);

        assertNotNull(mainPage.getImportantQuestionText());
    }

    @AfterEach
    public void teardown() {
        driver.quit();
    }
}
