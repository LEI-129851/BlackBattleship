package iscteiul.ista.blackbattleship.robot.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.robot.pages.UserStory5Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * Classe de testes Selenide + JUnit 5 para validar a User Story 5.
 */
@Epic("BlackBattleship")
@Feature("robot")
public class UserStory5SelenideTest {

    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private static final String EXPECTED_NICKNAME = "Dinis129820";
    private UserStory5Page userStory5Page;

    /**
     * Configura o Selenide e o listener do Allure antes da execução dos testes.
     */
    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "945x1012";
        Configuration.timeout = 10000;
        if (!SelenideLogger.hasListener("AllureSelenide")) {
            SelenideLogger.addListener("AllureSelenide",
                    new AllureSelenide().screenshots(true).savePageSource(false));
        }
    }

    /**
     * Abre a página do jogo, fecha o popup de cookies e inicializa o Page Object.
     */
    @BeforeEach
    public void setUp() {
        open(BASE_URL);
        userStory5Page = page(UserStory5Page.class);
        userStory5Page.closeCookiePopupIfPresent();
    }

    /**
     * Valida que o nickname introduzido na janela "Who are you?" fica visível no ecrã de jogo.
     */
    @Test
    @Story("US5 – Definir nickname do jogador")
    @DisplayName("Validar definição e apresentação do nickname ao jogar contra o robot")
    public void userStoryTest5() {
        userStory5Page.clickPlayVsRobot();
        userStory5Page.submitNickname(EXPECTED_NICKNAME);
        userStory5Page.verifyDisplayedNickname(EXPECTED_NICKNAME);
    }

    /**
     * Fecha a sessão do browser após cada teste para garantir isolamento.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}
