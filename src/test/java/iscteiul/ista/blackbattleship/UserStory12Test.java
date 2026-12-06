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
 * Testes de aceitação da US12 – Consultar as opções para remover anúncios.
 * <p>
 * Critérios: o link "Remove ads" do rodapé abre a página do plano,
 * com o texto "The ads go away. For both of you.".
 */
public class UserStory12Test {

    private WebDriver driver;
    private UserStory12 pagina;

    /** Abre a página principal com a janela em 945x1012 (tamanho usado na gravação) e recusa os cookies. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        pagina = new UserStory12(driver);
        pagina.abrir();
        pagina.definirTamanhoJanela(945, 1012);
        pagina.recusarCookies();
    }

    /** Fecha o browser. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** "Remove ads" abre a página do plano sem anúncios. */
    @Test
    @DisplayName("US12 – Remove ads abre a página do plano")
    public void removerAnunciosAbrePaginaDoPlano() {
        BasePage.pausa();
        pagina.clicarRemoverAnunciosNoRodape();
        BasePage.pausa();

        assertEquals("The ads go away. For both of you.", pagina.descricaoPlano());
        assertTrue(pagina.urlAtual().contains("pricing"), "O URL devia conter pricing");
    }
}
