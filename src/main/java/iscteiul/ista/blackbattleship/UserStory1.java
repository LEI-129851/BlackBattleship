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
 * Page Object Class correspondente à User Story 1 (Consultar as regras do jogo).
 * Encapsula os elementos e operações da secção de regras na página principal do Battleship.
 */
public class UserStory1 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(css = ".cms-content > h2:nth-child(2)")
    private WebElement rulesHeading;

    @FindBy(css = ".cms-content > p:nth-child(3)")
    private WebElement rulesDescription;

    @FindBy(css = "p:nth-child(7) > strong:nth-child(1)")
    private WebElement simpleMissileLabel;

    @FindBy(xpath = "//strong[contains(.,'Big missile')]")
    private WebElement bigMissileLabel;

    @FindBy(xpath = "//strong[contains(.,'Missile rain')]")
    private WebElement missileRainLabel;

    @FindBy(xpath = "//strong[contains(.,'Nuclear missile')]")
    private WebElement nuclearMissileLabel;

    /**
     * Construtor da classe Page Object para a US1.
     *
     * @param driver instância ativa do WebDriver
     */
    public UserStory1(WebDriver driver) {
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
     * Obtém o título da secção de regras do jogo.
     *
     * @return texto do título das regras
     */
    public String getRulesHeadingText() {
        scrollToElement(rulesHeading);
        return rulesHeading.getText().trim();
    }

    /**
     * Obtém o parágrafo principal das regras (dimensão da grelha e composição da frota).
     *
     * @return texto descritivo das regras
     */
    public String getRulesDescriptionText() {
        scrollToElement(rulesDescription);
        return rulesDescription.getText().trim();
    }

    /**
     * Obtém o nome da arma míssil simples.
     *
     * @return texto do míssil simples
     */
    public String getSimpleMissileText() {
        scrollToElement(simpleMissileLabel);
        return simpleMissileLabel.getText().trim();
    }

    /**
     * Obtém o nome da arma míssil grande.
     *
     * @return texto do míssil grande
     */
    public String getBigMissileText() {
        scrollToElement(bigMissileLabel);
        return bigMissileLabel.getText().trim();
    }

    /**
     * Obtém o nome da arma chuva de mísseis.
     *
     * @return texto da chuva de mísseis
     */
    public String getMissileRainText() {
        scrollToElement(missileRainLabel);
        return missileRainLabel.getText().trim();
    }

    /**
     * Obtém o nome da arma míssil nuclear.
     *
     * @return texto do míssil nuclear
     */
    public String getNuclearMissileText() {
        scrollToElement(nuclearMissileLabel);
        return nuclearMissileLabel.getText().trim();
    }
}