package iscteiul.ista.blackbattleship.navegacao.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.navegacao.pages.PaginaPrincipalPage;
import iscteiul.ista.blackbattleship.navegacao.pages.TicTacToePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Classe de testes Selenide com JUnit 5 para validar os critérios de aceitação da User Story 2:
 * navegação pelo menu de jogos para o Tic Tac Toe e regresso ao Battleship.
 */
@Epic("BlackBattleship")
@Feature("Navegação")
public class UserStory2SelenideTest {

    private PaginaPrincipalPage paginaPrincipal;

    /**
     * Configura o navegador Chrome e associa o listener do Allure Report antes dos testes.
     */
    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1052x799";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    /**
     * Instancia a página principal e abre o site do Battleship antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        paginaPrincipal = page(PaginaPrincipalPage.class).abrir();
    }

    /**
     * Navega para o Tic Tac Toe através do menu de jogos e regressa ao Battleship.
     */
    @Test
    @Story("US2 – Explorar menu de jogos")
    @DisplayName("Navegar para o Tic Tac Toe e regressar ao Battleship")
    @Description("Verifica se é possível navegar para o Tic Tac Toe através do menu de jogos e voltar à página principal do Battleship.")
    public void testUserStory2NavegarOutrosJogos() {
        TicTacToePage ticTacToePage = paginaPrincipal.navegarParaTicTacToe();
        webdriver().shouldHave(urlContaining("/en/tic-tac-toe"));
        ticTacToePage.validarTituloTicTacToe();

        paginaPrincipal = ticTacToePage.voltarParaBattleship();
        webdriver().shouldHave(urlContaining("/en/battleship"));
        paginaPrincipal.validarTituloBattleship();
    }

    /**
     * Fecha o navegador após a execução de cada teste.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}