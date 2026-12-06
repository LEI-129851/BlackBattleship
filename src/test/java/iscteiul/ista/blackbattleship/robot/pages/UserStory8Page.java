package iscteiul.ista.blackbattleship.robot.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object Selenide para a User Story 8 (abandonar um jogo em curso).
 */
public class UserStory8Page {

    /** Botão "Play vs robot" na página inicial. */
    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private SelenideElement playVsRobotButton;

    /** Campo de texto para introduzir o nickname caso surja a janela "Who are you?". */
    @FindBy(css = ".input-xl")
    private SelenideElement nicknameInput;

    /** Botão "Continue" para confirmar o nickname. */
    @FindBy(css = ".p-3 > .btn")
    private SelenideElement continueButton;

    /** Indicador de jogo ativo ("Attack your opponent!"). */
    @FindBy(css = ".attack-text")
    private SelenideElement attackStatusLabel;

    /** Botão "Abort game" apresentado durante a partida. */
    @FindBy(xpath = "//button[contains(.,'Abort game')]")
    private SelenideElement abortGameButton;

    /** Botão de confirmação de saída no diálogo modal. */
    @FindBy(css = ".btn-danger")
    private SelenideElement confirmAbortButton;

    /**
     * Aguarda até 5 segundos pelo popup de cookies ("Do not consent") e fecha-o, caso apareça.
     */
    @Step("Fechar popup de cookies se estiver visível")
    public void closeCookiePopupIfPresent() {
        try {
            SelenideElement doNotConsentBtn = $x("//button[contains(., 'Do not consent') or .//p[contains(., 'Do not consent')]]");
            doNotConsentBtn.shouldBe(visible, Duration.ofSeconds(5)).click();
            sleep(500);
        } catch (Throwable ignored) {
            // O popup de cookies não apareceu ou já estava fechado
        }
    }

    /**
     * Clica no botão "Play vs robot" para iniciar uma partida.
     */
    @Step("Clicar no botão 'Play vs robot'")
    public void clickPlayVsRobot() {
        playVsRobotButton.shouldBe(visible).click();
        sleep(1000);
    }

    /**
     * Preenche o nickname e clica em "Continue" caso a janela "Who are you?" apareça.
     *
     * @param nickname nome de utilizador a introduzir
     */
    @Step("Preencher nickname '{nickname}' caso a janela 'Who are you?' apareça")
    public void enterNicknameIfPrompted(String nickname) {
        try {
            nicknameInput.shouldBe(visible, Duration.ofSeconds(4)).click();
            nicknameInput.clear();
            nicknameInput.setValue(nickname);
            sleep(1000);
            continueButton.shouldBe(visible).click();
        } catch (Throwable ignored) {
            // A janela "Who are you?" não apareceu nesta sessão
        }
    }

    /**
     * Verifica que a partida está ativa e que o botão "Abort game" está visível.
     */
    @Step("Verificar que o botão 'Abort game' está visível durante o jogo")
    public void verifyAbortButtonVisible() {
        attackStatusLabel.shouldBe(visible);
        abortGameButton.shouldBe(visible);
        sleep(1000);
    }

    /**
     * Clica em "Abort game", confirma o abandono e verifica o regresso à página inicial.
     */
    @Step("Abandonar o jogo, confirmar e validar o regresso ao ecrã inicial")
    public void abortAndVerifyReturnHome() {
        abortGameButton.shouldBe(visible).click();
        sleep(1000);
        confirmAbortButton.shouldBe(visible).click();
        sleep(1000);
        webdriver().shouldHave(urlContaining("battleship"));
        playVsRobotButton.shouldBe(visible).shouldHave(text("Play vs robot"));
    }
}
