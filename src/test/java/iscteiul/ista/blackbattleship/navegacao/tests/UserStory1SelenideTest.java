package iscteiul.ista.blackbattleship.navegacao.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.navegacao.pages.PaginaPrincipalPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;

/**
 * Classe de testes Selenide com JUnit 5 para validar os critérios de aceitação da User Story 1:
 * consulta das regras do jogo (grelha 10x10, frota de cinco navios e tipos de mísseis).
 */
@Epic("BlackBattleship")
@Feature("Navegação")
public class UserStory1SelenideTest {

    private PaginaPrincipalPage paginaPrincipal;

    /**
     * Configura o navegador Chrome e associa o listener do Allure Report antes dos testes.
     */
    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1051x797";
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
     * Valida o título das regras, a dimensão da grelha, a composição da frota e os quatro tipos de mísseis.
     */
    @Test
    @Story("US1 – Consultar regras do jogo")
    @DisplayName("Validar regras da grelha 10x10, frota e armamento")
    @Description("Verifica se a secção de regras apresenta o título esperado, a grelha 10x10 com cinco navios e as quatro armas disponíveis.")
    public void testUserStory1ConsultarRegras() {
        paginaPrincipal.validarTituloEDescricaoRegras();
        paginaPrincipal.validarTiposDeMisseis();
    }

    /**
     * Fecha o navegador após a execução de cada teste.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}