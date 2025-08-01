package steps;

import io.cucumber.java.pt.Dado;
import org.openqa.selenium.WebDriver;
import support.BaseSteps;

public class AbrirGoogleSteps {

    @Dado("Que acesso o google")
    public void queAcessoOGoogle() {
        BaseSteps.iniciarDriver(); // garante que o driver está iniciado
        WebDriver driver = BaseSteps.getDriver();
        driver.get("https://www.google.com");
    }
}

