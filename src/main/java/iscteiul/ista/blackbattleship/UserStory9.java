package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da US9 – Convidar um amigo para jogar.
 * <p>
 * Página principal do jogo, com o botão "Play with a friend" e o link de convite
 * que aparece depois de a sala ser criada.
 */
public class UserStory9 extends BasePage {

    /** Botão "Play with a friend". */
    @FindBy(css = ".w-100:nth-child(1) > .btn-lg .flex-grow-1")
    private WebElement botaoJogarComAmigo;

    /** Link de convite para partilhar com o amigo. */
    @FindBy(css = ".copy-text > span")
    private WebElement linkConvite;

    /**
     * @param driver driver do browser
     */
    public UserStory9(WebDriver driver) {
        super(driver);
    }

    /** Clica em "Play with a friend". */
    public void clicarJogarComAmigo() {
        clicar(botaoJogarComAmigo);
    }

    /**
     * Espera pelo link de convite.
     *
     * @return {@code true} se o link de convite estiver visível
     */
    public boolean linkConviteVisivel() {
        return wait.until(ExpectedConditions.visibilityOf(linkConvite)).isDisplayed();
    }

    /** @return texto do link de convite */
    public String textoLinkConvite() {
        return textoDe(linkConvite);
    }
}
