package iscteiul.ista.blackbattleship.navegacao.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Página-objeto principal da aplicação Battleship em papergames.io.
 * Encapsula a abertura da página, a gestão do aviso de cookies e as operações
 * sobre as regras do jogo, o menu de jogos, o ranking diário e as perguntas frequentes.
 */
public class PaginaPrincipalPage {

    private static final String URL_BATTLESHIP = "https://papergames.io/en/battleship";

    // --- Elementos gerais da página ---
    @FindBy(css = ".h3")
    private SelenideElement tituloPrincipalPagina;

    // --- Elementos US1: Regras do jogo ---
    @FindBy(css = ".cms-content > h2:nth-child(2)")
    private SelenideElement tituloRegras;

    @FindBy(css = ".cms-content > p:nth-child(3)")
    private SelenideElement descricaoRegras;

    @FindBy(css = "p:nth-child(7) > strong:nth-child(1)")
    private SelenideElement missilSimples;

    @FindBy(xpath = "//strong[contains(.,'Big missile')]")
    private SelenideElement missilGrande;

    @FindBy(xpath = "//strong[contains(.,'Missile rain')]")
    private SelenideElement chuvaMisseis;

    @FindBy(xpath = "//strong[contains(.,'Nuclear missile')]")
    private SelenideElement missilNuclear;

    // --- Elementos US2: Menu de jogos ---
    @FindBy(xpath = "//ul//a[contains(@href, '/en/tic-tac-toe')]")
    private SelenideElement linkTicTacToe;

    // --- Elementos US3: Ranking diário ---
    @FindBy(css = ".d-flex > .c-gray-600")
    private SelenideElement tituloRankingDiario;

    @FindBy(css = ".item:nth-child(1) .text-truncate")
    private SelenideElement primeiroJogadorRanking;

    @FindBy(css = ".p-1:nth-child(1)")
    private SelenideElement temporizadorRanking;

    @FindBy(linkText = "See all")
    private SelenideElement linkSeeAll;

    // --- Elementos US4: Perguntas frequentes (FAQ) ---
    @FindBy(css = ".col-12 > h2")
    private SelenideElement tituloFaq;

    @FindBy(css = "h3:nth-child(5)")
    private SelenideElement perguntaNumeroNavios;

    @FindBy(css = "p:nth-child(6)")
    private SelenideElement respostaNumeroNavios;

    /**
     * Abre a página principal do Battleship e recusa os cookies caso o aviso surja.
     *
     * @return a própria instância de {@link PaginaPrincipalPage}
     */
    @Step("Abrir a página principal do Battleship e recusar cookies se aparecerem")
    public PaginaPrincipalPage abrir() {
        open(URL_BATTLESHIP);
        recusarCookies();
        return this;
    }

    /**
     * Recusa o consentimento de cookies ("Do not consent") se a janela surgir.
     */
    @Step("Recusar cookies caso o diálogo de consentimento esteja visível")
    public void recusarCookies() {
        try {
            $(".fc-cta-do-not-consent").shouldBe(visible, Duration.ofSeconds(4)).click();
            sleep(1000);
        } catch (Throwable ignored) {
            // O aviso de cookies não surgiu nesta sessão
        }
    }

    /**
     * Verifica se o título da secção de regras e a descrição da grelha 10x10 com cinco navios estão visíveis.
     */
    @Step("Validar título e descrição das regras da grelha 10x10 e cinco navios")
    public void validarTituloEDescricaoRegras() {
        tituloRegras.scrollIntoView("{block: 'center'}")
                .shouldBe(visible)
                .shouldHave(text("Rules of Battleship game online"));
        sleep(1000);

        descricaoRegras.scrollIntoView("{block: 'center'}")
                .shouldBe(visible)
                .shouldHave(text("10x10"))
                .shouldHave(text("five ships"));
        sleep(1000);
    }

    /**
     * Verifica se os quatro tipos de mísseis estão visíveis na secção de regras.
     */
    @Step("Validar os quatro tipos de mísseis disponíveis")
    public void validarTiposDeMisseis() {
        missilSimples.scrollIntoView("{block: 'center'}")
                .shouldBe(visible)
                .shouldHave(text("Simple missile"));
        sleep(1000);

        missilGrande.scrollIntoView("{block: 'center'}")
                .shouldBe(visible)
                .shouldHave(text("Big missile"));
        sleep(1000);

        chuvaMisseis.scrollIntoView("{block: 'center'}")
                .shouldBe(visible)
                .shouldHave(text("Missile rain"));
        sleep(1000);

        missilNuclear.scrollIntoView("{block: 'center'}")
                .shouldBe(visible)
                .shouldHave(text("Nuclear missile"));
        sleep(1000);
    }

    /**
     * Seleciona o jogo Tic Tac Toe no menu de jogos para abrir a respetiva página.
     *
     * @return instância de {@link TicTacToePage} correspondente à página do Tic Tac Toe
     */
    @Step("Navegar para o jogo Tic Tac Toe através do menu de jogos")
    public TicTacToePage navegarParaTicTacToe() {
        linkTicTacToe.shouldBe(visible);
        sleep(1000);
        linkTicTacToe.click();
        sleep(1000);
        return page(TicTacToePage.class);
    }

    /**
     * Valida que o título principal da página do Battleship está visível.
     */
    @Step("Validar título principal 'Battleship Online'")
    public void validarTituloBattleship() {
        tituloPrincipalPagina.shouldBe(visible)
                .shouldHave(text("Battleship Online"));
        sleep(1000);
    }

    /**
     * Desloca a página até ao ranking diário e verifica o título, o primeiro jogador e o temporizador.
     */
    @Step("Validar secção do ranking diário, jogadores e temporizador")
    public void validarRankingDiario() {
        tituloRankingDiario.scrollIntoView("{block: 'center'}")
                .shouldBe(visible)
                .shouldHave(text("Daily leaderboard, ends in"));
        sleep(1000);
        primeiroJogadorRanking.shouldBe(visible);
        temporizadorRanking.shouldBe(visible);
        sleep(1000);
    }

    /**
     * Clica na ligação "See all" do ranking diário para abrir a página completa do torneio.
     *
     * @return instância de {@link TorneioDiarioPage} correspondente à página aberta
     */
    @Step("Clicar em 'See all' para abrir a página completa do torneio diário")
    public TorneioDiarioPage clicarSeeAll() {
        linkSeeAll.scrollIntoView("{block: 'center'}").shouldBe(visible);
        sleep(1000);
        linkSeeAll.click();
        sleep(1000);
        return page(TorneioDiarioPage.class);
    }

    /**
     * Desloca a página até às perguntas frequentes e valida o título da secção.
     */
    @Step("Validar título da secção de perguntas frequentes (FAQ)")
    public void validarTituloFaq() {
        tituloFaq.scrollIntoView("{block: 'center'}")
                .shouldBe(visible)
                .shouldHave(text("Frequently asked questions"));
        sleep(1000);
    }

    /**
     * Valida a pergunta sobre o número de navios no Battleship e a respetiva resposta.
     *
     * @param respostaEsperada texto completo esperado na resposta
     */
    @Step("Validar pergunta e resposta sobre o número de navios")
    public void validarPerguntaERespostaNumeroNavios(String respostaEsperada) {
        perguntaNumeroNavios.scrollIntoView("{block: 'center'}")
                .shouldBe(visible)
                .shouldHave(text("How many ships are in Battleship?"));
        sleep(1000);
        respostaNumeroNavios.scrollIntoView("{block: 'center'}")
                .shouldBe(visible)
                .shouldHave(text(respostaEsperada));
        sleep(1000);
    }
}