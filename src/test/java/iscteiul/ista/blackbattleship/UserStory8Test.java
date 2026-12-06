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
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 para validar os critérios de aceitação da User Story 8.
 */
public class UserStory8Test {

    private WebDriver driver;
    private UserStory8 userStory8;
    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private static final String PLAYER_NICKNAME = "Dinis129820";

    /**
     * Inicializa o ChromeDriver, define o tamanho da janela, abre a página do jogo
     * e fecha o popup de cookies ("Do not consent"), caso surja.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(945, 1012));
        driver.get(BASE_URL);

        closeCookiePopupIfPresent();
        userStory8 = new UserStory8(driver);
    }

    /**
     * Valida os critérios de aceitação da US8:
     * 1) O botão "Abort game" está visível durante o jogo;
     * 2) Ao clicar e confirmar, o jogo termina e o utilizador regressa à página inicial.
     */
    @Test
    public void userStoryTest8() {
        userStory8.clickPlayVsRobot();
        userStory8.enterNicknameIfPrompted(PLAYER_NICKNAME);

        assertTrue(userStory8.isAbortGameButtonVisible(),
                "O botão 'Abort game' deve estar visível durante o jogo.");

        userStory8.abortAndConfirmGame();

        assertEquals("Play vs robot", userStory8.getHomePlayButtonText(),
                "Após confirmar o abandono, o jogo deve terminar e regressar ao ecrã inicial.");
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