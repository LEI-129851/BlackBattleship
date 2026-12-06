package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente à User Story 2 (Navegar para outros jogos).
 * Encapsula os elementos e operações de navegação entre o Battleship e o Tic Tac Toe.
 */
public class UserStory2 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(xpath = "//ul//a[contains(@href, '/en/tic-tac-toe')]")
    private WebElement ticTacToeLink;

    @FindBy(xpath = "//ul//a[contains(@href, '/en/battleship')]")
    private WebElement battleshipLink;

    @FindBy(css = ".h3")
    private WebElement pageHeading;

    /**
     * Construtor da classe Page Object para a US2.
     *
     * @param driver instância ativa do WebDriver
     */
    public UserStory2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Pausa a execução durante o tempo especificado em milissegundos para simular interação humana.
     *
     * @param millis duração da pausa em ms
     */
    private void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Seleciona o jogo Tic Tac Toe na lista de jogos e aguarda o carregamento da página.
     */
    public void navigateToTicTacToe() {
        wait.until(ExpectedConditions.elementToBeClickable(ticTacToeLink));
        pause(1000);
        ticTacToeLink.click();
        wait.until(ExpectedConditions.urlContains("/en/tic-tac-toe"));
        pause(1000);
    }

    /**
     * Seleciona o jogo Battleship na lista de jogos para regressar à página principal da batalha naval.
     */
    public void navigateToBattleship() {
        wait.until(ExpectedConditions.elementToBeClickable(battleshipLink));
        pause(1000);
        battleshipLink.click();
        wait.until(ExpectedConditions.urlContains("/en/battleship"));
        pause(1000);
    }

    /**
     * Obtém o texto do título principal da página atual.
     *
     * @return título principal visível na página
     */
    public String getPageHeadingText() {
        wait.until(ExpectedConditions.visibilityOf(pageHeading));
        return pageHeading.getText().trim();
    }

    /**
     * Obtém o URL atual da janela do navegador.
     *
     * @return URL atual
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
