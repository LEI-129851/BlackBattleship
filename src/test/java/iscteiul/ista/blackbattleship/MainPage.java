package iscteiul.ista.blackbattleship;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

// page_url = https://www.jetbrains.com/
public class MainPage {

    private final WebDriver driver;

    @FindBy(xpath = "//div[@data-test='main-menu-item' and @data-test-marker='Products']")
    public WebElement seeDeveloperToolsButton;

    @FindBy(xpath = "//*[@data-test='suggestion-link']")
    public WebElement findYourToolsButton;

    @FindBy(xpath = "//div[@data-test='main-menu-item' and @data-test-marker='Products']")
    public WebElement toolsMenu;

    @FindBy(css = "[data-test='site-header-search-action']")
    public WebElement searchButton;

    @FindBy(css = "button.ch2-allow-all-btn")
    public WebElement cookieAllowButton;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /**
     * Fecha o popup de cookies clicando em "Accept All".
     * Se o popup não aparecer (por exemplo, cookies já aceites), não faz nada.
     */
    public void closePopUp() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(cookieAllowButton))
                    .click();
        } catch (TimeoutException e) {
            // popup não apareceu: segue o teste
        }
    }
}
