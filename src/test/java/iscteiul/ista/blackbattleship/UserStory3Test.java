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
 * Classe de testes JUnit 5 para validar os critérios de aceitação da User Story 3:
 * consulta do ranking diário, temporizador e acesso à página completa do torneio.
 */
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 userStory3;

    /**
     * Inicializa o ChromeDriver, abre a página do Battleship e fecha o popup de cookies caso surja.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1053, 800));
        driver.get("https://papergames.io/en/battleship");

        try {
            WebDriverWait cookieWait = new WebDriverWait(driver, Duration.ofSeconds(4));
            WebElement doNotConsentBtn = cookieWait.until(
                    ExpectedConditions.elementToBeClickable(By.cssSelector(".fc-cta-do-not-consent"))
            );
            doNotConsentBtn.click();
        } catch (Exception ignored) {
            // O popup de cookies não apareceu nesta sessão
        }

        userStory3 = new UserStory3(driver);
    }

    /**
     * Verifica se o ranking diário e o tempo restante são apresentados na página principal
     * e se o link "See all" abre a página completa do torneio diário.
     */
    @Test
    public void testUserStory3ConsultarRankingDiario() {
        assertEquals("Daily leaderboard, ends in", userStory3.getLeaderboardHeadingText(),
                "O título da secção do ranking diário deve estar visível.");
        assertTrue(userStory3.isLeaderboardPlayerDisplayed(),
                "A lista de jogadores do ranking diário deve estar visível.");
        assertTrue(userStory3.isCountdownTimerDisplayed(),
                "O temporizador do ranking diário deve estar visível.");

        userStory3.clickSeeAll();
        assertTrue(userStory3.getCurrentUrl().contains("/en/t/"),
                "O URL deve passar a conter /en/t/ após clicar em See all.");
        assertTrue(userStory3.isTournamentPageTitleDisplayed(),
                "A página completa do torneio diário deve apresentar o título do torneio.");
    }

    /**
     * Fecha o navegador após a execução do teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
