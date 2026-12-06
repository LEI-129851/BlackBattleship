package iscteiul.ista.blackbattleship;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da US12 – Consultar as opções para remover anúncios.
 * <p>
 * Link "Remove ads" do rodapé da página principal e página do plano sem anúncios.
 * <p>
 * Nota: na gravação do Selenium IDE usou-se o menu lateral, mas essa opção só aparece
 * a quem já escolheu um nickname. Num browser limpo (como o dos testes) o caminho
 * fiável é o link do rodapé, que é o critério de aceitação original da US12.
 */
public class UserStory12 extends BasePage {

    /** Link "Remove ads" do rodapé. */
    @FindBy(css = "footer a[href='/en/pricing/plus'], a.text-reset[href='/en/pricing/plus']")
    private WebElement linkRemoverAnuncios;

    /** Texto de apresentação do plano. */
    @FindBy(css = ".c-gray-800")
    private WebElement descricaoPlano;

    /**
     * @param driver driver do browser
     */
    public UserStory12(WebDriver driver) {
        super(driver);
    }

    /** Desce até ao rodapé e clica em "Remove ads". */
    public void clicarRemoverAnunciosNoRodape() {
        WebElement link = linkRemoverAnuncios;
        wait.until(d -> link.isDisplayed());
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", link);
        pausa();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .ignoring(ElementClickInterceptedException.class)
                .until(d -> {
                    link.click();
                    return true;
                });
    }

    /**
     * Espera que a página do plano carregue.
     *
     * @return texto de apresentação do plano
     */
    public String descricaoPlano() {
        wait.until(ExpectedConditions.urlContains("pricing"));
        return textoDe(descricaoPlano);
    }
}
