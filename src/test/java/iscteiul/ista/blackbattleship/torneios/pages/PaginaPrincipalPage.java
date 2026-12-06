package iscteiul.ista.blackbattleship.torneios.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Página-objeto da página principal do Battleship Online (papergames.io).
 * <p>
 * Reúne as ações de partida dos cenários da suite "torneios": recusar cookies,
 * escolher o nickname, jogar com um amigo, criar torneio, menu lateral e rodapé.
 */
public class PaginaPrincipalPage {

    /** Endereço da página principal do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Pausa entre passos, para a execução se parecer com a de uma pessoa. */
    private static final int PAUSA_MS = 1000;

    @FindBy(xpath = "//button[contains(.,'Do not consent')]")
    private SelenideElement botaoRecusarCookies;

    @FindBy(css = "input[placeholder='Nickname']")
    private SelenideElement campoNickname;

    @FindBy(xpath = "//button[contains(.,'Continue')]")
    private SelenideElement botaoContinuar;

    @FindBy(css = ".w-100:nth-child(1) > .btn-lg .flex-grow-1")
    private SelenideElement botaoJogarComAmigo;

    @FindBy(css = ".position-relative > .front")
    private SelenideElement botaoCriarTorneio;

    @FindBy(xpath = "//button[.//*[@data-icon='bars']]")
    private SelenideElement botaoMenu;

    @FindBy(xpath = "//a[@href='/en/t/my-tournaments'][.//*[@data-icon='trophy']]")
    private SelenideElement opcaoMeusTorneios;

    @FindBy(css = "footer a[href='/en/pricing/plus'], a.text-reset[href='/en/pricing/plus']")
    private SelenideElement linkRemoverAnuncios;

    /**
     * Abre a página principal do jogo.
     *
     * @return página principal
     */
    @Step("Abrir a página da batalha naval")
    public static PaginaPrincipalPage abrir() {
        open(URL);
        return page(PaginaPrincipalPage.class);
    }

    /**
     * Recusa o popup de cookies ("Do not consent"), se aparecer.
     *
     * @return esta página
     */
    @Step("Recusar os cookies")
    public PaginaPrincipalPage recusarCookies() {
        clicarSeAparecer(botaoRecusarCookies, 8);
        return this;
    }

    /**
     * Preenche a janela "Who are you?", se aparecer.
     *
     * @param nickname nickname a usar
     * @return esta página
     */
    @Step("Escolher o nickname \"{0}\" (se for pedido)")
    public PaginaPrincipalPage escolherNicknameSePedido(String nickname) {
        try {
            campoNickname.shouldBe(visible, Duration.ofSeconds(5)).setValue(nickname);
            sleep(PAUSA_MS);
            botaoContinuar.click();
        } catch (AssertionError e) {
            // a janela não apareceu: o nickname já estava definido
        }
        return this;
    }

    /**
     * Pré-condição das páginas que exigem identificação: sem nickname o site responde
     * "You are not authenticated". O nickname de convidado só é pedido ao começar um jogo,
     * por isso cria-se uma sala com um amigo, escolhe-se o nickname e volta-se ao início.
     *
     * @param nickname nickname a usar
     * @return página principal, já com o jogador identificado
     */
    @Step("Entrar como convidado com o nickname \"{0}\"")
    public PaginaPrincipalPage entrarComoConvidado(String nickname) {
        botaoJogarComAmigo.click();
        sleep(PAUSA_MS);
        escolherNicknameSePedido(nickname);
        sleep(PAUSA_MS);
        return abrir();
    }

    /**
     * Clica em "Play with a friend" e escolhe o nickname, se for pedido.
     *
     * @param nickname nickname a usar
     * @return sala de jogo privada
     */
    @Step("Clicar em \"Play with a friend\"")
    public SalaAmigoPage jogarComAmigo(String nickname) {
        sleep(PAUSA_MS);
        botaoJogarComAmigo.click();
        sleep(PAUSA_MS);
        escolherNicknameSePedido(nickname);
        return page(SalaAmigoPage.class);
    }

    /**
     * Clica em "Create tournament".
     *
     * @return página de criação de torneio
     */
    @Step("Clicar em \"Create tournament\"")
    public CriarTorneioPage criarTorneio() {
        sleep(PAUSA_MS);
        botaoCriarTorneio.click();
        return page(CriarTorneioPage.class);
    }

    /**
     * Abre o menu lateral (botão ☰).
     *
     * @return esta página
     */
    @Step("Abrir o menu lateral")
    public PaginaPrincipalPage abrirMenu() {
        sleep(PAUSA_MS);
        botaoMenu.click();
        return this;
    }

    /**
     * Clica em "My tournaments" no menu lateral, depois de o menu acabar de abrir
     * (a opção fica visível e dentro do ecrã).
     *
     * @return página "My tournaments"
     */
    @Step("Clicar em \"My tournaments\" no menu lateral")
    public MeusTorneiosPage abrirMeusTorneios() {
        opcaoMeusTorneios.shouldBe(visible);
        Selenide.Wait().until(d -> opcaoMeusTorneios.getLocation().getX() >= 0);
        sleep(PAUSA_MS);
        opcaoMeusTorneios.click();
        return page(MeusTorneiosPage.class);
    }

    /**
     * Desce até ao rodapé e clica em "Remove ads".
     * <p>
     * No menu lateral esta opção só aparece a quem já tem nickname; num browser limpo
     * o caminho fiável é o link do rodapé.
     *
     * @return página do plano sem anúncios
     */
    @Step("Clicar em \"Remove ads\" no rodapé")
    public PlanoSemAnunciosPage abrirRemoverAnuncios() {
        linkRemoverAnuncios.shouldBe(visible).scrollIntoView("{block: 'center'}");
        sleep(PAUSA_MS);
        linkRemoverAnuncios.click();
        return page(PlanoSemAnunciosPage.class);
    }

    private static void clicarSeAparecer(SelenideElement elemento, int segundos) {
        try {
            elemento.shouldBe(visible, Duration.ofSeconds(segundos)).click();
        } catch (AssertionError e) {
            // o elemento não apareceu: segue o teste
        }
    }
}
