package iscteiul.ista.blackbattleship.robot.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.robot.pages.UserStory6Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * Classe de testes Selenide + JUnit 5 para validar a User Story 6.
 */
@Epic("BlackBattleship")
@Feature("robot")
public class UserStory6SelenideTest {

    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private static final String PLAYER_NICKNAME = "Dinis129820";
    private static final String EXPECTED_OPPONENT = "Paper Man";
    private UserStory6Page userStory6Page;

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
        userStory6Page = page(UserStory6Page.class);
        userStory6Page.closeCookiePopupIfPresent();
    }

    /**
     * Valida que ao iniciar uma partida contra o robot, o adversário apresentado é "Paper Man".
     */
    @Test
    @Story("US6 – Iniciar partida contra o robot")
    @DisplayName("Validar que o adversário da partida é o robot 'Paper Man'")
    public void userStoryTest6() {
        userStory6Page.clickPlayVsRobot();
        userStory6Page.enterNicknameIfPrompted(PLAYER_NICKNAME);
        userStory6Page.verifyOpponentName(EXPECTED_OPPONENT);
    }

    /**
     * Fecha a sessão do browser após cada teste.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}
