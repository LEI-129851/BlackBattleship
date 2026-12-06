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
 * Classe de testes JUnit 5 para validar os critérios de aceitação da User Story 4:
 * consulta da secção de perguntas frequentes e verificação da pergunta sobre o número de navios e respetiva resposta.
 */
public class UserStory4Test {

    private WebDriver driver;
    private UserStory4 userStory4;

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

        userStory4 = new UserStory4(driver);
    }

    /**
     * Verifica se a secção de FAQ está visível e apresenta a pergunta sobre o número de navios
     * acompanhada da resposta completa.
     */
    @Test
    public void testUserStory4ConsultarPerguntasFrequentes() {
        assertEquals("Frequently asked questions", userStory4.getFaqHeadingText(),
                "O título da secção de perguntas frequentes deve estar visível.");

        assertEquals("How many ships are in Battleship?", userStory4.getHowManyShipsQuestionText(),
                "A pergunta sobre o número de navios deve estar visível.");

        String expectedAnswer = "Each player has five ships: one of 5 squares, one of 4, two of 3 and one of 2, "
                + "so 17 squares in all to sink. On papergames.io the fleet is placed at random on your 10x10 grid "
                + "when the game starts, so you can start firing right away.";
        assertEquals(expectedAnswer, userStory4.getHowManyShipsAnswerText(),
                "A resposta deve descrever a frota de 5 navios na grelha 10x10.");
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
