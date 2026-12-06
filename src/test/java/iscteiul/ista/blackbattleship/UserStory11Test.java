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
 * Testes de aceitação da US11 – Consultar os meus torneios.
 * <p>
 * Critérios: o menu tem a opção "My tournaments" e, ao clicar, abre a página
 * "My tournaments".
 * <p>
 * Pré-condição: o jogador já escolheu um nickname (sem isso o site mostra
 * "You are not authenticated").
 */
public class UserStory11Test {

    private WebDriver driver;
    private UserStory11 pagina;

    /** Abre a página principal com a janela em 945x1012 (menu recolhido) e recusa os cookies. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        pagina = new UserStory11(driver);
        pagina.abrir();
        pagina.definirTamanhoJanela(945, 1012);
        pagina.recusarCookies();
    }

    /** Fecha o browser. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** O menu lateral leva à página "My tournaments". */
    @Test
    @DisplayName("US11 – O menu abre a página My tournaments")
    public void menuAbrePaginaMeusTorneios() {
        // pré-condição: o jogador já tem nickname (a página exige identificação)
        pagina.entrarComoConvidado("Daniel129853");

        pagina.abrirMenu();
        BasePage.pausa();
        pagina.clicarMeusTorneios();
        BasePage.pausa();

        assertEquals("My tournaments", pagina.tituloPagina());
        assertTrue(pagina.urlAtual().contains("my-tournaments"), "O URL devia conter my-tournaments");
    }
}
