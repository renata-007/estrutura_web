package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AbrirGoogle {

    private WebDriver driver;

    public AbrirGoogle(WebDriver driver) {
        this.driver = driver;
    }

    // Abre a página com a URL informada
    public void openPagina(String url) {
        driver.get(url);
    }

    // Preenche o campo de email (exemplo de campo)
    public void preencherCampoEmail(String campo, String valor) {
        WebElement elemento = driver.findElement(By.name(campo));
        elemento.clear();
        elemento.sendKeys(valor);
    }

    // Preenche o campo de senha (exemplo de campo)
    public void preencherCampoSenha(String campo, String valor) {
        WebElement elemento = driver.findElement(By.name(campo));
        elemento.clear();
        elemento.sendKeys(valor);
    }

    // Clica em um botão que contenha o texto informado
    public void clicarEmLogar(String texto) {
        WebElement botao = driver.findElement(By.xpath("//button[contains(text(), '" + texto + "')]"));
        botao.click();
    }

    // Valida se um elemento está presente na página (exemplo simples)
    public void validarLogin(String campo) {
        WebElement elemento = driver.findElement(By.name(campo));
        if (!elemento.isDisplayed()) {
            throw new RuntimeException("Validação de login falhou: elemento não encontrado.");
        }
    }
}
