package iscteiul.ista.blackbattleship.torneios.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Configuração comum aos testes da suite "torneios":
 * Chrome, tempo de espera e integração com o Allure Report.
 */
@Epic("BlackBattleship")
@Feature("Amigos, torneios e planos")
public abstract class TesteBase {

    /** Nickname usado nos testes. */
    protected static final String NICKNAME = "Daniel129853";

    /** Configura o Selenide e liga os passos e screenshots ao Allure. */
    @BeforeAll
    static void configurarSelenide() {
        Configuration.browser = "chrome";
        Configuration.timeout = 15000;
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    /** Fecha o browser no fim de cada teste, para o seguinte começar limpo. */
    @AfterEach
    void fecharBrowser() {
        closeWebDriver();
    }
}
