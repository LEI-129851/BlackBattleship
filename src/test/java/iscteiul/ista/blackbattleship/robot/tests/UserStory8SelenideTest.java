package iscteiul.ista.blackbattleship.robot.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.robot.pages.UserStory8Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * Classe de testes Selenide + JUnit 5 para validar a User Story 8.
 */
@Epic("BlackBattleship")
@Feature("robot")
public class UserStory8SelenideTest {

    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private static final String PLAYER_NICKNAME = "Dinis129820";
    private UserStory8Page userStory8Page;

    /**
     * Configura o Selenide e o listener do Allure antes da execução dos testes.
     */
    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "945x1012";
        Configuration.timeout = 15000;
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
        userStory8Page = page(UserStory8Page.class);
        userStory8Page.closeCookiePopupIfPresent();
    }

    /**
     * Valida que o botão "Abort game" está visível durante a partida e que,
     * ao clicar e confirmar, o jogo termina e regressa ao ecrã inicial.
     */
    @Test
    @Story("US8 – Abandonar um jogo")
    @DisplayName("Validar abandono de partida em curso e regresso ao menu principal")
    public void userStoryTest8() {
        userStory8Page.clickPlayVsRobot();
        userStory8Page.enterNicknameIfPrompted(PLAYER_NICKNAME);
        userStory8Page.verifyAbortButtonVisible();
        userStory8Page.abortAndVerifyReturnHome();
    }

    /**
     * Fecha a sessão do browser após cada teste.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}
