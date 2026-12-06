package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação da US9 – Convidar um amigo para jogar.
 * <p>
 * Critérios: ao clicar em "Play with a friend" é criada uma sala de jogo
 * e é mostrado um link de convite.
 */
public class UserStory9Test {

    private WebDriver driver;
    private UserStory9 pagina;

    /** Abre a página principal com a janela em 1280x800 e recusa os cookies. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        pagina = new UserStory9(driver);
        pagina.abrir();
        pagina.definirTamanhoJanela(1280, 800);
        pagina.recusarCookies();
    }

    /** Fecha o browser. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** Criar um jogo com um amigo mostra o link de convite. */
    @Test
    @DisplayName("US9 – Play with a friend mostra o link de convite")
    public void jogarComAmigoMostraLinkDeConvite() {
        BasePage.pausa();
        pagina.clicarJogarComAmigo();
        BasePage.pausa();
        pagina.escolherNicknameSePedido("Daniel129853");

        assertTrue(pagina.linkConviteVisivel(), "O link de convite devia estar visível");
        assertFalse(pagina.textoLinkConvite().isEmpty(), "O link de convite não devia estar vazio");
    }
}
