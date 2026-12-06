package iscteiul.ista.blackbattleship;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente à User Story 4 (Consultar as perguntas frequentes).
 * Encapsula os elementos e operações da secção de FAQ na página principal do Battleship.
 */
public class UserStory4 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(css = ".col-12 > h2")
    private WebElement faqHeading;

    @FindBy(css = "h3:nth-child(5)")
    private WebElement howManyShipsQuestion;

    @FindBy(css = "p:nth-child(6)")
    private WebElement howManyShipsAnswer;

    /**
     * Construtor da classe Page Object para a US4.
     *
     * @param driver instância ativa do WebDriver
     */
    public UserStory4(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Desloca a página até ao elemento indicado com uma pequena pausa para simular leitura humana.
     *
     * @param element elemento WebElement alvo
     */
    private void scrollToElement(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        pause(1000);
    }

    /**
     * Pausa a execução durante o tempo especificado em milissegundos.
     *
     * @param millis duração da pausa em ms
     */
    private void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Obtém o título da secção de perguntas frequentes.
     *
     * @return texto do título da secção de FAQ
     */
    public String getFaqHeadingText() {
        scrollToElement(faqHeading);
        return faqHeading.getText().trim();
    }

    /**
     * Obtém o texto da pergunta sobre o número de navios no Battleship.
     *
     * @return texto da pergunta
     */
    public String getHowManyShipsQuestionText() {
        scrollToElement(howManyShipsQuestion);
        return howManyShipsQuestion.getText().trim();
    }

    /**
     * Obtém o texto da resposta sobre a composição da frota e dimensão da grelha.
     *
     * @return texto da resposta
     */
    public String getHowManyShipsAnswerText() {
        scrollToElement(howManyShipsAnswer);
        return howManyShipsAnswer.getText().trim();
    }
}
