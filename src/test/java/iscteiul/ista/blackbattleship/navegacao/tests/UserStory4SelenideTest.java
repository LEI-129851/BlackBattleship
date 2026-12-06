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
 * Classe de testes Selenide com JUnit 5 para validar os critérios de aceitação da User Story 4:
 * consulta da secção de perguntas frequentes (FAQ).
 */
@Epic("BlackBattleship")
@Feature("Navegação")
public class UserStory4SelenideTest {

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
     * Valida o título da secção de FAQ e a pergunta e resposta sobre o número de navios.
     */
    @Test
    @Story("US4 – Consultar perguntas frequentes")
    @DisplayName("Validar secção de FAQ e pergunta sobre o número de navios")
    @Description("Verifica o título das perguntas frequentes e valida a pergunta sobre o número de navios e a respetiva resposta.")
    public void testUserStory4ConsultarPerguntasFrequentes() {
        paginaPrincipal.validarTituloFaq();

        String respostaEsperada = "Each player has five ships: one of 5 squares, one of 4, two of 3 and one of 2, "
                + "so 17 squares in all to sink. On papergames.io the fleet is placed at random on your 10x10 grid "
                + "when the game starts, so you can start firing right away.";
        paginaPrincipal.validarPerguntaERespostaNumeroNavios(respostaEsperada);
    }

    /**
     * Fecha o navegador após a execução de cada teste.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}