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
 * Classe de testes JUnit 5 para validar os critérios de aceitação da User Story 7.
 */
public class UserStory7Test {

    private WebDriver driver;
    private UserStory7 userStory7;
    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private static final String PLAYER_NICKNAME = "Dinis129820";

    /**
     * Inicializa o ChromeDriver, define a resolução da janela, abre o jogo
     * e fecha o popup de cookies ("Do not consent"), caso apareça.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(BASE_URL);

        closeCookiePopupIfPresent();
        userStory7 = new UserStory7(driver);
    }

    /**
     * Valida os três critérios de aceitação da US7:
     * 1) O tabuleiro "Your boats" é mostrado;
     * 2) O contador de armas mostra 2 mísseis grandes no início do jogo;
     * 3) Aparece a indicação "Attack your opponent!" na vez do jogador.
     */
    @Test
    public void userStoryTest7() {
        userStory7.clickPlayVsRobot();
        userStory7.enterNicknameIfPrompted(PLAYER_NICKNAME);

        assertEquals("Your boats", userStory7.getYourBoatsHeaderText(),
                "O tabuleiro 'Your boats' deve estar visível com a frota do jogador.");
        assertEquals("2", userStory7.getBigMissilesCount(),
                "O contador de armas deve mostrar 2 mísseis grandes no início da partida.");
        assertEquals("Attack your opponent!", userStory7.getAttackPromptText(),
                "Deve aparecer a indicação 'Attack your opponent!' quando é a vez do jogador.");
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