package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da US10 – Criar um torneio.
 * <p>
 * Página principal (botão "Create tournament") e página de criação de torneio.
 */
public class UserStory10 extends BasePage {

    /** Botão "Create tournament" da página principal. */
    @FindBy(css = ".position-relative > .front")
    private WebElement botaoCriarTorneio;

    /** Título da página de criação de torneio. */
    @FindBy(css = "h1")
    private WebElement titulo;

    /**
     * @param driver driver do browser
     */
    public UserStory10(WebDriver driver) {
        super(driver);
    }

    /** Clica em "Create tournament". */
    public void clicarCriarTorneio() {
        clicar(botaoCriarTorneio);
    }

    /**
     * Espera que a página de criação de torneio carregue.
     *
     * @return título da página
     */
    public String tituloPaginaTorneio() {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("h1"), "Tournament creation"));
        return textoDe(titulo);
    }
}
