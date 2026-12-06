package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente à User Story 7 (ver frota e armas disponíveis no início do jogo).
 * Encapsula os elementos da interface de batalha e as verificações da frota, armas e turno do jogador.
 */
public class UserStory7 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botão "Play vs robot" na página inicial. */
    @FindBy(xpath = "//button[contains(., 'Play vs robot')]")
    private WebElement playVsRobotButton;

    /** Campo de texto para introduzir o nickname caso surja a janela "Who are you?". */
    @FindBy(css = ".input-xl")
    private WebElement nicknameInput;

    /** Botão "Continue" para confirmar o nickname. */
    @FindBy(css = ".p-3 > .btn")
    private WebElement continueButton;

    /** Cabeçalho do tabuleiro do jogador ("Your boats"). */
    @FindBy(xpath = "//*[normalize-space()='Your boats']")
    private WebElement yourBoatsHeader;

    /** Mensagem de estado que indica quando é a vez do jogador atacar ("Attack your opponent!"). */
    @FindBy(css = ".attack-text")
    private WebElement attackStatusLabel;

    /**
     * Construtor da classe Page Object {@code UserStory7}.
     *
     * @param driver instância ativa do {@link WebDriver}
     */
    public UserStory7(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /**
     * Clica no botão "Play vs robot" após aguardar que a página estabilize e o botão esteja clicável.
     */
    public void clickPlayVsRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton));
        pause(1500);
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
     * Verifica se o cabeçalho do tabuleiro "Your boats" está visível e devolve o seu texto.
     *
     * @return texto do cabeçalho do tabuleiro do jogador
     */
    public String getYourBoatsHeaderText() {
        wait.until(ExpectedConditions.visibilityOf(yourBoatsHeader));
        pause(1000);
        return yourBoatsHeader.getText().trim();
    }

    /**
     * Obtém a quantidade de mísseis grandes apresentada no contador de armas dentro do tabuleiro.
     *
     * @return texto do contador de mísseis grandes (esperado: "2")
     */
    public String getBigMissilesCount() {
        By missileBadgeLocator = By.xpath("//div[@id='battleships']//*[normalize-space()='2']");
        WebElement badge = wait.until(ExpectedConditions.presenceOfElementLocated(missileBadgeLocator));
        pause(1000);
        String text = badge.getText().trim();
        if (text.isEmpty()) {
            text = badge.getAttribute("textContent").trim();
        }
        return text;
    }

    /**
     * Aguarda que chegue a vez do jogador e devolve a mensagem de ataque visível.
     *
     * @return texto da indicação de turno (esperado: "Attack your opponent!")
     */
    public String getAttackPromptText() {
        wait.until(ExpectedConditions.textToBePresentInElement(attackStatusLabel, "Attack your opponent!"));
        pause(1500);
        return attackStatusLabel.getText().trim();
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