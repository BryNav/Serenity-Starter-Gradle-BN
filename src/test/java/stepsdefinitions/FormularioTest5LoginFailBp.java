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
import questions.TxtCompraExitosa;
import tasks.LoginBp;
import tasks.LoginBpIngresar;
import tasks.ProcesoCompraFinal;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;

public class FormularioTest5LoginFailBp {
    @Managed
    WebDriver browser;

    @Before
    public void setup() {
        OnStage.setTheStage(Cast.ofStandardActors());
        OnStage.theActorCalled("Cris").can(BrowseTheWeb.with(browser));
        browser.manage().window().maximize();
    }


    @Given("Cris ingresa {string} y {string} incorrectos")
    public void cris_ingresa_y_incorrectos(String user, String pass) {
        EnvironmentVariables environmentVariables = Serenity.environmentVariables();
        String baseUrl = EnvironmentSpecificConfiguration.from(environmentVariables).getProperty("base.url.banca");
        OnStage.theActorInTheSpotlight().attemptsTo(
                Open.url(baseUrl),
                LoginBp.satisfactorio(user,pass)
        );
    }

    @When("Se encuentra en la banca web de personas")
    public void se_encuentra_en_la_banca_web_de_personas() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                LoginBpIngresar.clickIngreso()
        );


    }


    @Then("Procedo a visualizar Tu usuario o contrasena estan incorrectos.")
    public void procedo_a_visualizar_tu_usuario_o_contrasena_estan_incorrectos() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }


}
