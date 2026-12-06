package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Classe base das Page Object Classes do jogo Battleship Online (papergames.io).
 * <p>
 * Reúne as operações comuns a todos os cenários: abrir a página, definir o tamanho
 * da janela, recusar o popup de cookies, escolher o nickname e esperar pelos elementos.
 * Evita repetir o mesmo código em cada Page Object.
 */
public abstract class BasePage {

    /** Página principal do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Driver do browser usado no teste. */
    protected final WebDriver driver;

    /** Espera explícita usada nas interações com a página. */
    protected final WebDriverWait wait;

    private static final By BOTAO_RECUSAR_COOKIES = By.xpath("//button[contains(.,'Do not consent')]");
    private static final By CAMPO_NICKNAME = By.xpath("//input[@placeholder='Nickname']");
    private static final By BOTAO_CONTINUAR = By.xpath("//button[contains(.,'Continue')]");
    private static final By BOTAO_JOGAR_COM_AMIGO = By.cssSelector(".w-100:nth-child(1) > .btn-lg .flex-grow-1");

    /**
     * Inicializa a página e os elementos anotados com {@code @FindBy}.
     *
     * @param driver driver do browser
     */
    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /** Abre a página da batalha naval. */
    public void abrir() {
        driver.get(URL);
    }

    /**
     * Define o tamanho da janela do browser.
     *
     * @param largura largura em píxeis
     * @param altura  altura em píxeis
     */
    public void definirTamanhoJanela(int largura, int altura) {
        driver.manage().window().setSize(new Dimension(largura, altura));
    }

    /** Recusa o popup de cookies ("Do not consent"), se aparecer. */
    public void recusarCookies() {
        clicarSeAparecer(BOTAO_RECUSAR_COOKIES, 8);
    }

    /**
     * Preenche a janela "Who are you?" com o nickname indicado, se a janela aparecer.
     *
     * @param nickname nickname a usar no jogo
     */
    public void escolherNicknameSePedido(String nickname) {
        try {
            WebElement campo = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(CAMPO_NICKNAME));
            campo.clear();
            campo.sendKeys(nickname);
            pausa();
            wait.until(ExpectedConditions.elementToBeClickable(BOTAO_CONTINUAR)).click();
        } catch (TimeoutException e) {
            // a janela não apareceu: o nickname já estava definido
        }
    }

    /**
     * Pré-condição para páginas que exigem identificação (ex.: "My tournaments"):
     * um browser limpo não tem nickname, e o site responde "You are not authenticated".
     * O nickname de convidado só é pedido ao começar um jogo, por isso abre-se
     * "Play with a friend", escolhe-se o nickname (como na US5) e volta-se à página principal.
     *
     * @param nickname nickname a usar
     */
    public void entrarComoConvidado(String nickname) {
        wait.until(ExpectedConditions.elementToBeClickable(BOTAO_JOGAR_COM_AMIGO)).click();
        pausa();
        escolherNicknameSePedido(nickname);
        pausa();
        abrir();
        pausa();
    }

    /** @return URL atual do browser */
    public String urlAtual() {
        return driver.getCurrentUrl();
    }

    /**
     * Espera que o elemento fique clicável e clica nele.
     *
     * @param elemento elemento a clicar
     */
    protected void clicar(WebElement elemento) {
        wait.until(ExpectedConditions.elementToBeClickable(elemento)).click();
    }

    /**
     * Clica numa opção do menu lateral. Espera que o menu acabe de abrir
     * (a opção fica parada e dentro do ecrã) e repete o clique se outro
     * elemento o intercetar durante a animação.
     *
     * @param opcao opção do menu a clicar
     */
    protected void clicarOpcaoMenu(WebElement opcao) {
        wait.until(d -> {
            try {
                int antes = opcao.getLocation().getX();
                Thread.sleep(300);
                int depois = opcao.getLocation().getX();
                return opcao.isDisplayed() && antes >= 0 && antes == depois;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            } catch (RuntimeException e) {
                return false;
            }
        });
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .ignoring(ElementClickInterceptedException.class)
                .until(d -> {
                    opcao.click();
                    return true;
                });
    }

    /**
     * Espera que o elemento fique visível e devolve o seu texto.
     *
     * @param elemento elemento a ler
     * @return texto do elemento, sem espaços nas pontas
     */
    protected String textoDe(WebElement elemento) {
        return wait.until(ExpectedConditions.visibilityOf(elemento)).getText().trim();
    }

    private void clicarSeAparecer(By localizador, int segundos) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(segundos))
                    .until(ExpectedConditions.elementToBeClickable(localizador))
                    .click();
        } catch (TimeoutException e) {
            // o elemento não apareceu: segue o teste
        }
    }

    /** Pausa de 1 segundo, para a execução se parecer com a de uma pessoa. */
    public static void pausa() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
