package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Classe de testes JUnit 5 para validar os critérios de aceitação da User Story 5.
 */
public class UserStory5Test {

    private WebDriver driver;
    private UserStory5 userStory5;
    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private static final String EXPECTED_NICKNAME = "Dinis129820";

    /**
     * Inicializa o ChromeDriver, ajusta a janela, abre a página do jogo
     * e fecha o popup de cookies ("Do not consent"), caso surja.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(945, 1012));
        driver.get(BASE_URL);

        closeCookiePopupIfPresent();
        userStory5 = new UserStory5(driver);
    }

    /**
     * Verifica se, após clicar em "Play vs robot", introduzir um nickname e clicar em "Continue",
     * o nome escolhido aparece corretamente visível no ecrã de jogo.
     */
    @Test
    public void userStoryTest5() {
        userStory5.clickPlayVsRobot();
        userStory5.enterNickname(EXPECTED_NICKNAME);
        userStory5.clickContinue();

        String actualNickname = userStory5.getDisplayedNickname();
        assertEquals(EXPECTED_NICKNAME, actualNickname,
                "O nickname introduzido deve aparecer visível no ecrã de jogo.");
    }

    /**
     * Encerra a sessão do browser após cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Procura e clica no botão "Do not consent" do aviso de cookies, ignorando caso não apareça.
     */
    private void closeCookiePopupIfPresent() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(4));
            WebElement doNotConsentBtn = shortWait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(., 'Do not consent') or .//p[contains(., 'Do not consent')]]")
            ));
            doNotConsentBtn.click();
        } catch (Exception ignored) {
            // O popup de cookies não apareceu ou já estava fechado
        }
    }
}