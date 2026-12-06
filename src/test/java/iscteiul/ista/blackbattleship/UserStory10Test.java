package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação da US10 – Criar um torneio.
 * <p>
 * Critérios: ao clicar em "Create tournament" abre a página de criação de torneio,
 * com o título "Tournament creation".
 */
public class UserStory10Test {

    private WebDriver driver;
    private UserStory10 pagina;

    /** Abre a página principal com a janela em 1280x800 e recusa os cookies. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        pagina = new UserStory10(driver);
        pagina.abrir();
        pagina.definirTamanhoJanela(1280, 800);
        pagina.recusarCookies();
    }

    /** Fecha o browser. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** "Create tournament" abre a página de criação de torneio. */
    @Test
    @DisplayName("US10 – Create tournament abre a página de criação de torneio")
    public void criarTorneioAbrePaginaDeCriacao() {
        BasePage.pausa();
        pagina.clicarCriarTorneio();
        BasePage.pausa();
        pagina.escolherNicknameSePedido("Daniel129853");

        assertEquals("Tournament creation", pagina.tituloPaginaTorneio());
        assertTrue(pagina.urlAtual().contains("create-tournament"), "O URL devia conter create-tournament");
    }
}
