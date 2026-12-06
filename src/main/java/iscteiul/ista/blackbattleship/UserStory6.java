package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente à User Story 6 (iniciar partida contra o robot "Paper Man").
 * Encapsula os elementos da interface e as ações necessárias para verificar o adversário no jogo.
 */
public class UserStory6 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botão "Play vs robot" na página inicial. */
    @FindBy(css = ".w-100:nth-child(2) > .btn")
    private WebElement playVsRobotButton;

    /** Campo de texto para introduzir o nickname caso surja a janela "Who are you?". */
    @FindBy(css = ".input-xl")
    private WebElement nicknameInput;

    /** Botão "Continue" para confirmar o nickname. */
    @FindBy(css = ".p-3 > .btn")
    private WebElement continueButton;

    /** Elemento que apresenta o nome do adversário no ecrã de jogo. */
    @FindBy(css = ".flex-grow-1:nth-child(2) > .text-truncate")
    private WebElement opponentNameLabel;

    /**
     * Construtor da classe Page Object {@code UserStory6}.
     *
     * @param driver instância ativa do {@link WebDriver}
     */
    public UserStory6(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Clica no botão "Play vs robot" após aguardar que esteja clicável.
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
     * Obtém o nome do adversário apresentado no ecrã de jogo.
     *
     * @return texto visível correspondente ao nome do adversário
     */
    public String getOpponentName() {
        wait.until(ExpectedConditions.visibilityOf(opponentNameLabel));
        pause(1500);
        return opponentNameLabel.getText().trim();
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