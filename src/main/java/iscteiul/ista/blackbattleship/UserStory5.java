package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente à User Story 5 (definir nickname ao iniciar jogo contra o robot).
 * Encapsula os elementos da interface e as ações do utilizador na página de Batalha Naval do Papergames.
 */
public class UserStory5 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botão "Play vs robot" na página inicial. */
    @FindBy(css = ".w-100:nth-child(2) > .btn")
    private WebElement playVsRobotButton;

    /** Campo de texto para introduzir o nickname na janela "Who are you?". */
    @FindBy(css = ".input-xl")
    private WebElement nicknameInput;

    /** Botão "Continue" para confirmar o nickname. */
    @FindBy(css = ".p-3 > .btn")
    private WebElement continueButton;

    /** Elemento onde o nickname do jogador é apresentado no ecrã de jogo. */
    @FindBy(css = ".text-end > .text-truncate")
    private WebElement displayedNicknameLabel;

    /**
     * Construtor da classe Page Object {@code UserStory5}.
     *
     * @param driver instância ativa do {@link WebDriver}
     */
    public UserStory5(WebDriver driver) {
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
     * Seleciona o campo de texto e escreve o nickname fornecido.
     *
     * @param nickname nome de utilizador a introduzir
     */
    public void enterNickname(String nickname) {
        wait.until(ExpectedConditions.visibilityOf(nicknameInput));
        pause(1000);
        nicknameInput.click();
        nicknameInput.clear();
        nicknameInput.sendKeys(nickname);
    }

    /**
     * Clica no botão "Continue" para submeter o nickname e entrar na partida.
     */
    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        pause(1000);
        continueButton.click();
    }

    /**
     * Obtém o texto do nickname apresentado no ecrã de jogo.
     *
     * @return texto visível correspondente ao nickname do jogador
     */
    public String getDisplayedNickname() {
        wait.until(ExpectedConditions.visibilityOf(displayedNicknameLabel));
        pause(1500);
        return displayedNicknameLabel.getText().trim();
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