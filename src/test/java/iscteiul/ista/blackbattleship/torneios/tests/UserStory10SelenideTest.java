package iscteiul.ista.blackbattleship.torneios.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.torneios.pages.PaginaPrincipalPage;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Teste de aceitação da US10 – Criar um torneio (Selenide).
 * <p>
 * Como jogador, quero criar um torneio privado para jogar com o meu grupo.
 */
public class UserStory10SelenideTest extends TesteBase {

    /** Janela de 1280x800, como na gravação do Selenium IDE. */
    @BeforeEach
    void definirTamanhoJanela() {
        Configuration.browserSize = "1280x800";
    }

    /** "Create tournament" abre a página de criação de torneio. */
    @Test
    @Story("US10 – Criar um torneio")
    @DisplayName("US10 – \"Create tournament\" abre a página de criação de torneio")
    @Description("Critérios de aceitação da US10, verificados com Selenide.")
    void criarTorneioAbrePaginaDeCriacao() {
        PaginaPrincipalPage.abrir()
                .recusarCookies()
                .criarTorneio()
                .verificarPagina();
    }
}
