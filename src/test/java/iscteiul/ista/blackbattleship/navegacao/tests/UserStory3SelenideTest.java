package iscteiul.ista.blackbattleship.navegacao.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.navegacao.pages.PaginaPrincipalPage;
import iscteiul.ista.blackbattleship.navegacao.pages.TorneioDiarioPage;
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
 * Classe de testes Selenide com JUnit 5 para validar os critérios de aceitação da User Story 3:
 * consulta do ranking diário, temporizador e acesso à página completa do torneio.
 */
@Epic("BlackBattleship")
@Feature("Navegação")
public class UserStory3SelenideTest {

    private PaginaPrincipalPage paginaPrincipal;

    /**
     * Configura o navegador Chrome e associa o listener do Allure Report antes dos testes.
     */
    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1053x800";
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
     * Valida o ranking diário na página principal e a navegação para a página completa do torneio.
     */
    @Test
    @Story("US3 – Consultar ranking diário")
    @DisplayName("Validar ranking diário e navegar para a página completa do torneio")
    @Description("Verifica o cabeçalho, os jogadores e o temporizador do ranking diário, e valida a navegação através de 'See all'.")
    public void testUserStory3ConsultarRankingDiario() {
        paginaPrincipal.validarRankingDiario();

        TorneioDiarioPage torneioDiarioPage = paginaPrincipal.clicarSeeAll();
        webdriver().shouldHave(urlContaining("/en/t/"));
        torneioDiarioPage.validarTituloTorneioVisivel();
    }

    /**
     * Fecha o navegador após a execução de cada teste.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}