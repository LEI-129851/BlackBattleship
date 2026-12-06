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
 * Classe de testes JUnit 5 para validar os critérios de aceitação da User Story 6.
 */
public class UserStory6Test {

    private WebDriver driver;
    private UserStory6 userStory6;
    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private static final String PLAYER_NICKNAME = "Dinis129820";
    private static final String EXPECTED_OPPONENT = "Paper Man";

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
        userStory6 = new UserStory6(driver);
    }

    /**
     * Verifica se, ao iniciar um jogo contra o robot, o adversário apresentado é "Paper Man".
     */
    @Test
    public void userStoryTest6() {
        userStory6.clickPlayVsRobot();
        userStory6.enterNicknameIfPrompted(PLAYER_NICKNAME);

        String actualOpponent = userStory6.getOpponentName();
        assertEquals(EXPECTED_OPPONENT, actualOpponent,
                "O adversário apresentado no jogo deve ser o robot 'Paper Man'.");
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