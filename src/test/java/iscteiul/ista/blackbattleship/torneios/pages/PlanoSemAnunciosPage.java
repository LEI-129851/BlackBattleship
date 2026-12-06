package iscteiul.ista.blackbattleship.torneios.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Página-objeto da página do plano que remove os anúncios.
 */
public class PlanoSemAnunciosPage {

    @FindBy(css = ".c-gray-800")
    private SelenideElement descricao;

    /**
     * Verifica o URL e o texto de apresentação do plano.
     *
     * @return esta página
     */
    @Step("Verificar que a página do plano para remover anúncios é apresentada")
    public PlanoSemAnunciosPage verificarPagina() {
        webdriver().shouldHave(urlContaining("pricing"));
        descricao.shouldHave(exactText("The ads go away. For both of you."));
        return this;
    }
}
