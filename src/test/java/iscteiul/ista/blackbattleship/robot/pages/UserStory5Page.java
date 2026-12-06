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
 * Page Object Selenide para a User Story 5 (definir nickname ao iniciar partida contra o robot).
 */
public class UserStory5Page {

    /** Botão "Play vs robot" na página inicial. */
    @FindBy(css = ".w-100:nth-child(2) > .btn")
    private SelenideElement playVsRobotButton;

    /** Campo de texto para introduzir o nickname na janela "Who are you?". */
    @FindBy(css = ".input-xl")
    private SelenideElement nicknameInput;

    /** Botão "Continue" para confirmar o nickname. */
    @FindBy(css = ".p-3 > .btn")
    private SelenideElement continueButton;

    /** Elemento onde o nickname do jogador é apresentado no ecrã de jogo. */
    @FindBy(css = ".text-end > .text-truncate")
    private SelenideElement displayedNicknameLabel;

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
     * Clica no botão "Play vs robot" na página inicial.
     */
    @Step("Clicar no botão 'Play vs robot'")
    public void clickPlayVsRobot() {
        playVsRobotButton.shouldBe(visible).click();
        sleep(1000);
    }

    /**
     * Introduz o nickname no diálogo "Who are you?" e confirma em "Continue".
     *
     * @param nickname nome de utilizador a registar
     */
    @Step("Introduzir nickname '{nickname}' e clicar em 'Continue'")
    public void submitNickname(String nickname) {
        nicknameInput.shouldBe(visible).click();
        nicknameInput.clear();
        nicknameInput.setValue(nickname);
        sleep(1000);
        continueButton.shouldBe(visible).click();
    }

    /**
     * Verifica se o URL pertence ao jogo Battleship e se o nickname escolhido está visível no ecrã.
     *
     * @param expectedNickname nickname esperado na interface do jogo
     */
    @Step("Verificar que o nickname '{expectedNickname}' aparece visível no jogo")
    public void verifyDisplayedNickname(String expectedNickname) {
        webdriver().shouldHave(urlContaining("battleship"));
        displayedNicknameLabel.shouldBe(visible).shouldHave(text(expectedNickname));
        sleep(1000);
    }
}
