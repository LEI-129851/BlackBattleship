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
 * Page Object Selenide para a User Story 6 (iniciar partida contra o robot "Paper Man").
 */
public class UserStory6Page {

    /** Botão "Play vs robot" na página inicial. */
    @FindBy(css = ".w-100:nth-child(2) > .btn")
    private SelenideElement playVsRobotButton;

    /** Campo de texto para introduzir o nickname caso surja a janela "Who are you?". */
    @FindBy(css = ".input-xl")
    private SelenideElement nicknameInput;

    /** Botão "Continue" para confirmar o nickname. */
    @FindBy(css = ".p-3 > .btn")
    private SelenideElement continueButton;

    /** Elemento que apresenta o nome do adversário no ecrã de jogo. */
    @FindBy(css = ".flex-grow-1:nth-child(2) > .text-truncate")
    private SelenideElement opponentNameLabel;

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
     * Clica no botão "Play vs robot" para iniciar o jogo contra o computador.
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
     * Verifica que o jogo carregou e que o adversário apresentado é o esperado.
     *
     * @param expectedOpponent nome esperado do adversário (ex.: "Paper Man")
     */
    @Step("Verificar que o adversário apresentado é '{expectedOpponent}'")
    public void verifyOpponentName(String expectedOpponent) {
        webdriver().shouldHave(urlContaining("battleship"));
        opponentNameLabel.shouldBe(visible).shouldHave(text(expectedOpponent));
        sleep(1000);
    }
}
