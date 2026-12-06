package iscteiul.ista.blackbattleship.torneios.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.torneios.pages.PaginaPrincipalPage;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Teste de aceitação da US12 – Consultar as opções para remover anúncios (Selenide).
 * <p>
 * Como jogador, quero conhecer o plano que remove os anúncios para decidir se vale a pena subscrever.
 */
public class UserStory12SelenideTest extends TesteBase {

    /** Janela de 945x1012, como na gravação do Selenium IDE. */
    @BeforeEach
    void definirTamanhoJanela() {
        Configuration.browserSize = "945x1012";
    }

    /** "Remove ads" abre a página do plano. */
    @Test
    @Story("US12 – Consultar as opções para remover anúncios")
    @DisplayName("US12 – \"Remove ads\" abre a página do plano")
    @Description("Critérios de aceitação da US12, verificados com Selenide.")
    void removerAnunciosAbrePaginaDoPlano() {
        PaginaPrincipalPage.abrir()
                .recusarCookies()
                .abrirRemoverAnuncios()
                .verificarPagina();
    }
}
