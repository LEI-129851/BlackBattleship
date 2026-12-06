package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente à User Story 8 (abandonar um jogo em curso).
 * Encapsula os elementos e ações para sair de uma partida e regressar ao menu principal.
 */
public class UserStory8 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botão "Play vs robot" na página inicial. */
    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private WebElement playVsRobotButton;

    /** Campo de texto para introduzir o nickname caso surja a janela "Who are you?". */
    @FindBy(css = ".input-xl")
    private WebElement nicknameInput;

    /** Botão "Continue" para confirmar o nickname. */
    @FindBy(css = ".p-3 > .btn")
    private WebElement continueButton;

    /** Indicador de jogo ativo ("Attack your opponent!"). */
    @FindBy(css = ".attack-text")
    private WebElement attackStatusLabel;

    /** Botão "Abort game" apresentado durante a partida. */
    @FindBy(xpath = "//button[contains(.,'Abort game')]")
    private WebElement abortGameButton;

    /** Botão de confirmação de saída no diálogo modal. */
    @FindBy(css = ".btn-danger")
    private WebElement confirmAbortButton;

    /**
     * Construtor da classe Page Object {@code UserStory8}.
     *
     * @param driver instância ativa do {@link WebDriver}
     */
    public UserStory8(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /**
     * Clica no botão "Play vs robot" para iniciar uma partida.
     */
    public void clickPlayVsRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton));
        pause(1000);
        playVsRobotButton.click();
    }

    /**
     * Preenche o nickname e clica em "Continue" caso a janela "Who are you?" surja na nova sessão.
     *
     * @param nickname nome de utilizador a introduzir
     */
    public void enterNicknameIfPrompted(String nickname) {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            shortWait.until(ExpectedConditions.visibilityOf(nicknameInput));
            pause(1000);
            nicknameInput.click();
            nicknameInput.clear();
            nicknameInput.sendKeys(nickname);

            shortWait.until(ExpectedConditions.elementToBeClickable(continueButton));
            pause(1000);
            continueButton.click();
        } catch (Exception ignored) {
            // A janela "Who are you?" não apareceu nesta sessão
        }
    }

    /**
     * Aguarda que a partida comece e verifica se o botão "Abort game" está visível.
     *
     * @return {@code true} se o botão "Abort game" estiver visível no ecrã
     */
    public boolean isAbortGameButtonVisible() {
        wait.until(ExpectedConditions.visibilityOf(attackStatusLabel));
        wait.until(ExpectedConditions.visibilityOf(abortGameButton));
        pause(1000);
        return abortGameButton.isDisplayed();
    }

    /**
     * Clica no botão "Abort game" e confirma a saída da partida no diálogo modal.
     */
    public void abortAndConfirmGame() {
        wait.until(ExpectedConditions.elementToBeClickable(abortGameButton));
        pause(1000);
        abortGameButton.click();

        wait.until(ExpectedConditions.elementToBeClickable(confirmAbortButton));
        pause(1000);
        confirmAbortButton.click();
    }

    /**
     * Aguarda o regresso à página inicial e devolve o texto do botão "Play vs robot".
     *
     * @return texto do botão na página inicial após abandonar o jogo
     */
    public String getHomePlayButtonText() {
        wait.until(ExpectedConditions.visibilityOf(playVsRobotButton));
        pause(1500);
        return playVsRobotButton.getText().trim();
    }

    /**
     * Introduz uma pequena pausa para tornar a execução semelhante à interação humana.
     *
     * @param millis duração da pausa em milissegundos
     */
    private void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}