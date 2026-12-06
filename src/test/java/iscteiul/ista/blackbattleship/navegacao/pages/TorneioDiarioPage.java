package iscteiul.ista.blackbattleship.navegacao.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

/**
 * Página-objeto correspondente à página completa do torneio diário,
 * aberta após clicar em "See all" na secção do ranking diário.
 */
public class TorneioDiarioPage {

    @FindBy(css = ".tvh__name")
    private SelenideElement tituloTorneio;

    /**
     * Verifica se o cabeçalho com o nome do torneio diário está visível na página.
     */
    @Step("Validar que o título da página do torneio diário está visível")
    public void validarTituloTorneioVisivel() {
        tituloTorneio.shouldBe(visible);
    }
}
