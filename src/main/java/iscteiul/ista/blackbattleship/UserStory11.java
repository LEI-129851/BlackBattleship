package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da US11 – Consultar os meus torneios.
 * <p>
 * Menu lateral (botão ☰ e opção "My tournaments") e página "My tournaments".
 */
public class UserStory11 extends BasePage {

    /** Botão ☰ que abre o menu lateral. */
    @FindBy(xpath = "//button[.//*[@data-icon='bars']]")
    private WebElement botaoMenu;

    /** Opção "My tournaments" do menu lateral. */
    @FindBy(xpath = "//a[@href='/en/t/my-tournaments'][.//*[@data-icon='trophy']]")
    private WebElement linkMeusTorneios;

    /** Título da página "My tournaments". */
    @FindBy(css = "h1.mb-0")
    private WebElement titulo;

    /**
     * @param driver driver do browser
     */
    public UserStory11(WebDriver driver) {
        super(driver);
    }

    /** Abre o menu lateral. */
    public void abrirMenu() {
        clicar(botaoMenu);
    }

    /** Clica em "My tournaments". */
    public void clicarMeusTorneios() {
        clicarOpcaoMenu(linkMeusTorneios);
    }

    /**
     * Espera que a página "My tournaments" carregue.
     *
     * @return título da página dos torneios
     */
    public String tituloPagina() {
        wait.until(ExpectedConditions.urlContains("my-tournaments"));
        return textoDe(titulo);
    }
}
