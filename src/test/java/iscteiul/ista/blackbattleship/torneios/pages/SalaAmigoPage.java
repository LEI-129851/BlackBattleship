package iscteiul.ista.blackbattleship.torneios.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.empty;
import static com.codeborne.selenide.Condition.visible;

/**
 * Página-objeto da sala de jogo privada criada com "Play with a friend".
 */
public class SalaAmigoPage {

    @FindBy(css = ".copy-text > span")
    private SelenideElement linkConvite;

    /**
     * Verifica que o link de convite está visível e não está vazio.
     *
     * @return esta página
     */
    @Step("Verificar que o link de convite é apresentado")
    public SalaAmigoPage verificarLinkConvite() {
        linkConvite.shouldBe(visible).shouldNotBe(empty);
        return this;
    }
}
