package iscteiul.ista.blackbattleship;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente à User Story 3 (Consultar o ranking diário).
 * Encapsula os elementos da tabela classificativa diária, o temporizador e a navegação para o torneio completo.
 */
public class UserStory3 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(css = ".d-flex > .c-gray-600")
    private WebElement leaderboardHeading;

    @FindBy(css = ".item:nth-child(1) .text-truncate")
    private WebElement firstRankedPlayer;

    @FindBy(css = ".p-1:nth-child(1)")
    private WebElement countdownTimer;

    @FindBy(linkText = "See all")
    private WebElement seeAllLink;

    @FindBy(css = ".tvh__name")
    private WebElement tournamentPageTitle;

    /**
     * Construtor da classe Page Object para a US3.
     *
     * @param driver instância ativa do WebDriver
     */
    public UserStory3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Desloca a página até ao elemento indicado com uma pequena pausa para simular leitura humana.
     *
     * @param element elemento WebElement alvo
     */
    private void scrollToElement(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        pause(1000);
    }

    /**
     * Pausa a execução durante o tempo especificado em milissegundos.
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
     * Obtém o título da secção do ranking diário na página principal.
     *
     * @return texto do cabeçalho do ranking diário
     */
    public String getLeaderboardHeadingText() {
        scrollToElement(leaderboardHeading);
        return leaderboardHeading.getText().trim();
    }

    /**
     * Verifica se a lista de jogadores do ranking diário está visível.
     *
     * @return true se o primeiro jogador do ranking estiver visível
     */
    public boolean isLeaderboardPlayerDisplayed() {
        wait.until(ExpectedConditions.visibilityOf(firstRankedPlayer));
        return firstRankedPlayer.isDisplayed();
    }

    /**
     * Verifica se o temporizador com o tempo restante do ranking diário está visível.
     *
     * @return true se o temporizador estiver visível
     */
    public boolean isCountdownTimerDisplayed() {
        wait.until(ExpectedConditions.visibilityOf(countdownTimer));
        return countdownTimer.isDisplayed();
    }

    /**
     * Clica no link "See all" e aguarda o carregamento da página completa do torneio diário.
     */
    public void clickSeeAll() {
        scrollToElement(seeAllLink);
        wait.until(ExpectedConditions.elementToBeClickable(seeAllLink));
        seeAllLink.click();
        wait.until(ExpectedConditions.urlContains("/en/t/"));
        wait.until(ExpectedConditions.visibilityOf(tournamentPageTitle));
        pause(1000);
    }

    /**
     * Verifica se o cabeçalho da página completa do torneio diário está visível.
     *
     * @return true se o título do torneio estiver visível
     */
    public boolean isTournamentPageTitleDisplayed() {
        wait.until(ExpectedConditions.visibilityOf(tournamentPageTitle));
        return tournamentPageTitle.isDisplayed();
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
