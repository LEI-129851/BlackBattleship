package iscteiul.ista.blackbattleship.torneios.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Página-objeto da página "My tournaments".
 */
public class MeusTorneiosPage {

    @FindBy(css = "h1.mb-0")
    private SelenideElement titulo;

    /**
     * Verifica o título "My tournaments" e o URL da página.
     *
     * @return esta página
     */
    @Step("Verificar que a página \"My tournaments\" é apresentada")
    public MeusTorneiosPage verificarPagina() {
        webdriver().shouldHave(urlContaining("my-tournaments"));
        titulo.shouldHave(exactText("My tournaments"));
        return this;
    }
}
