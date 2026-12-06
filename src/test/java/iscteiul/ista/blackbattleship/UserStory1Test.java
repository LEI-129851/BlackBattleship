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
 * Classe de testes JUnit 5 para validar os critérios de aceitação da User Story 1:
 * consulta das regras, dimensão da grelha, frota e armas disponíveis.
 */
public class UserStory1Test {

    private WebDriver driver;
    private UserStory1 userStory1;

    /**
     * Inicializa o ChromeDriver, abre a página do Battleship e fecha o popup de cookies caso surja.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1051, 797));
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

        userStory1 = new UserStory1(driver);
    }

    /**
     * Verifica se a secção de regras apresenta o título esperado, a grelha 10x10 com 5 navios
     * e as quatro armas disponíveis no jogo.
     */
    @Test
    public void testUserStory1ConsultarRegras() {
        assertEquals("Rules of Battleship game online", userStory1.getRulesHeadingText(),
                "O título da secção de regras deve estar visível.");

        String rulesText = userStory1.getRulesDescriptionText();
        assertTrue(rulesText.contains("10x10"),
                "As regras devem indicar que a grelha tem dimensão 10x10.");
        assertTrue(rulesText.contains("five ships"),
                "As regras devem indicar que a frota é composta por cinco navios.");

        assertEquals("Simple missile", userStory1.getSimpleMissileText(),
                "Deve apresentar a arma Simple missile.");
        assertEquals("Big missile", userStory1.getBigMissileText(),
                "Deve apresentar a arma Big missile.");
        assertEquals("Missile rain", userStory1.getMissileRainText(),
                "Deve apresentar a arma Missile rain.");
        assertEquals("Nuclear missile", userStory1.getNuclearMissileText(),
                "Deve apresentar a arma Nuclear missile.");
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