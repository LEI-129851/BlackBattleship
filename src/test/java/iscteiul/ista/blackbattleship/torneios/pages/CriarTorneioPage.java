package iscteiul.ista.blackbattleship.torneios.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Página-objeto da página de criação de torneio.
 */
public class CriarTorneioPage {

    @FindBy(css = "h1")
    private SelenideElement titulo;

    /**
     * Verifica o título "Tournament creation" e o URL da página.
     *
     * @return esta página
     */
    @Step("Verificar que a página de criação de torneio é apresentada")
    public CriarTorneioPage verificarPagina() {
        webdriver().shouldHave(urlContaining("create-tournament"));
        titulo.shouldHave(exactText("Tournament creation"));
        return this;
    }
}
