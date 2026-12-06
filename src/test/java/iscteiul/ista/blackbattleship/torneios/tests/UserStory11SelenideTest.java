package iscteiul.ista.blackbattleship.torneios.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.torneios.pages.PaginaPrincipalPage;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Teste de aceitação da US11 – Consultar os meus torneios (Selenide).
 * <p>
 * Como jogador, quero ver a lista dos meus torneios para acompanhar aqueles em que participo.
 */
public class UserStory11SelenideTest extends TesteBase {

    /** Janela de 945x1012, como na gravação do Selenium IDE. */
    @BeforeEach
    void definirTamanhoJanela() {
        Configuration.browserSize = "945x1012";
    }

    /** O menu lateral abre a página "My tournaments". */
    @Test
    @Story("US11 – Consultar os meus torneios")
    @DisplayName("US11 – O menu lateral abre a página \"My tournaments\"")
    @Description("Critérios de aceitação da US11, verificados com Selenide.")
    void menuAbrePaginaMeusTorneios() {
        PaginaPrincipalPage.abrir()
                .recusarCookies()
                .entrarComoConvidado(NICKNAME)   // pré-condição: a página exige nickname
                .abrirMenu()
                .abrirMeusTorneios()
                .verificarPagina();
    }
}
