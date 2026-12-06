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
 * Page Object Selenide para a User Story 7 (ver frota e armas disponíveis no início do jogo).
 */
public class UserStory7Page {

    /** Botão "Play vs robot" na página inicial. */
    @FindBy(xpath = "//button[contains(., 'Play vs robot')]")
    private SelenideElement playVsRobotButton;

    /** Campo de texto para introduzir o nickname caso surja a janela "Who are you?". */
    @FindBy(css = ".input-xl")
    private SelenideElement nicknameInput;

    /** Botão "Continue" para confirmar o nickname. */
    @FindBy(css = ".p-3 > .btn")
    private SelenideElement continueButton;

    /** Cabeçalho do tabuleiro do jogador ("Your boats"). */
    @FindBy(xpath = "//*[normalize-space(text())='Your boats']")
    private SelenideElement yourBoatsHeader;

    /** Contador de mísseis grandes disponíveis para o jogador (valor inicial: "2"). */
    @FindBy(xpath = "//div[@id='battleships']//*[normalize-space(text())='2']")
    private SelenideElement bigMissilesCounter;

    /** Mensagem de estado que indica quando é a vez do jogador atacar ("Attack your opponent!"). */
    @FindBy(css = ".attack-text")
    private SelenideElement attackStatusLabel;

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
     * Valida os três critérios de aceitação da US7:
     * tabuleiro "Your boats", contador com "2" mísseis grandes e indicação "Attack your opponent!".
     */
    @Step("Verificar tabuleiro 'Your boats', 2 mísseis grandes e indicação 'Attack your opponent!'")
    public void verifyFleetWeaponsAndTurn() {
        webdriver().shouldHave(urlContaining("battleship"));
        yourBoatsHeader.shouldBe(visible).shouldHave(text("Your boats"));
        bigMissilesCounter.shouldBe(visible).shouldHave(text("2"));
        attackStatusLabel.shouldBe(visible).shouldHave(text("Attack your opponent!"));
        sleep(1000);
    }
}
