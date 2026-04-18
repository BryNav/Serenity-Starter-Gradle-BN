package stepsdefinitions;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.Cast;
import net.serenitybdd.screenplay.actors.OnStage;
import net.thucydides.model.util.EnvironmentVariables;
import org.openqa.selenium.WebDriver;
import tasks.ConfirmarFirmaCnb;
import net.serenitybdd.screenplay.actions.Click;
import userinterface.FormularioCnbPortal;

public class FormularioRegistrarCnbTask {
    @Managed
    WebDriver browser;

    @Before
    public void setup() {
        OnStage.setTheStage(Cast.ofStandardActors());
        OnStage.theActorCalled("Cris").can(BrowseTheWeb.with(browser));
        browser.manage().window().maximize();
    }


    @Given("el cliente inicia una solicitud CNB")
    public void el_cliente_inicia_una_solicitud_cnb() {
        EnvironmentVariables environmentVariables = Serenity.environmentVariables();
        String baseUrl = EnvironmentSpecificConfiguration.from(environmentVariables).getProperty("base.url.portales");
        OnStage.theActorInTheSpotlight().attemptsTo(
                Open.url(baseUrl+"/formulario/cnb"),
                Click.on(FormularioCnbPortal.BTN_ACEPTAR_cookies)
        );
        try { Thread.sleep(5000);} catch (InterruptedException e) { throw new RuntimeException(e); }
    }
    @When("confirma que tiene firma electronica")
    public void confirma_que_tiene_firma_electronica() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ConfirmarFirmaCnb.confirmarSi()
        );
        try { Thread.sleep(5000);} catch (InterruptedException e) { throw new RuntimeException(e); }

    }

    @Then("visualiza el mensaje {string}")
    public void visualiza_el_mensaje(String string) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

}
