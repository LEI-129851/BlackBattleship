package iscteiul.ista.blackbattleship.robot.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.robot.pages.UserStory7Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * Classe de testes Selenide + JUnit 5 para validar a User Story 7.
 */
@Epic("BlackBattleship")
@Feature("robot")
public class UserStory7SelenideTest {

    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private static final String PLAYER_NICKNAME = "Dinis129820";
    private UserStory7Page userStory7Page;

    /**
     * Configura o Selenide em ecrã completo (necessário para mostrar o tabuleiro "Your boats")
     * e regista o listener do Allure.
     */
    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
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
        WebDriverRunner.getWebDriver().manage().window().maximize();
        userStory7Page = page(UserStory7Page.class);
        userStory7Page.closeCookiePopupIfPresent();
    }

    /**
     * Valida a exibição da frota ("Your boats"), das armas iniciais (2 mísseis grandes)
     * e da indicação de turno ("Attack your opponent!").
     */
    @Test
    @Story("US7 – Ver a minha frota e as minhas armas")
    @DisplayName("Validar tabuleiro 'Your boats', 2 mísseis grandes e turno do jogador")
    public void userStoryTest7() {
        userStory7Page.clickPlayVsRobot();
        userStory7Page.enterNicknameIfPrompted(PLAYER_NICKNAME);
        userStory7Page.verifyFleetWeaponsAndTurn();
    }

    /**
     * Fecha a sessão do browser após cada teste.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}
