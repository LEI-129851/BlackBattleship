package iscteiul.ista.blackbattleship.navegacao.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Página-objeto correspondente à página do jogo Tic Tac Toe em papergames.io,
 * utilizada para validar a navegação entre jogos e o regresso ao Battleship.
 */
public class TicTacToePage {

    @FindBy(css = ".h3")
    private SelenideElement tituloPrincipalPagina;

    @FindBy(xpath = "//ul//a[contains(@href, '/en/battleship')]")
    private SelenideElement linkBattleship;

    /**
     * Valida que o título principal da página do Tic Tac Toe está visível.
     */
    @Step("Validar título principal 'Play Tic Tac Toe Online'")
    public void validarTituloTicTacToe() {
        tituloPrincipalPagina.shouldBe(visible)
                .shouldHave(text("Play Tic Tac Toe Online"));
        sleep(1000);
    }

    /**
     * Seleciona o jogo Battleship no menu de jogos para regressar à página principal.
     *
     * @return instância de {@link PaginaPrincipalPage} correspondente à página do Battleship
     */
    @Step("Regressar à página do Battleship através do menu de jogos")
    public PaginaPrincipalPage voltarParaBattleship() {
        linkBattleship.shouldBe(visible);
        sleep(1000);
        linkBattleship.click();
        sleep(1000);
        return page(PaginaPrincipalPage.class);
    }
}
