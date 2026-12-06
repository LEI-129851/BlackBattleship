package iscteiul.ista.blackbattleship.torneios.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.torneios.pages.PaginaPrincipalPage;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Teste de aceitação da US9 – Convidar um amigo para jogar (Selenide).
 * <p>
 * Como jogador, quero criar um jogo privado e partilhar um link para jogar com um amigo.
 */
public class UserStory9SelenideTest extends TesteBase {

    /** Janela de 1280x800, como na gravação do Selenium IDE. */
    @BeforeEach
    void definirTamanhoJanela() {
        Configuration.browserSize = "1280x800";
    }

    /** "Play with a friend" mostra o link de convite. */
    @Test
    @Story("US9 – Convidar um amigo para jogar")
    @DisplayName("US9 – \"Play with a friend\" mostra o link de convite")
    @Description("Critérios de aceitação da US9, verificados com Selenide.")
    void jogarComAmigoMostraLinkDeConvite() {
        PaginaPrincipalPage.abrir()
                .recusarCookies()
                .jogarComAmigo(NICKNAME)
                .verificarLinkConvite();
    }
}
