package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.questions.ResultadosDeBusqueda;
import edu.pe.cibertec.screenplay.tasks.BuscarProducto;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasItem;

public class BusquedaStepDefinitions {

    @Given("the user is on the OpenCart home page")
    public void theUserIsOnTheOpenCartHomePage() {
        OnStage.theActorCalled("Jose Fabricio").attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/index.php?route=common/home")
        );
    }

    @When("the user searches for the product {string}")
    public void theUserSearchesForTheProduct(String producto) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                BuscarProducto.conNombre(producto)
        );
    }

    @Then("the user should see at least one result with the name {string}")
    public void theUserShouldSeeAtLeastOneResult(String producto) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("Los títulos encontrados", ResultadosDeBusqueda.titulos(), hasItem(containsString(producto)))
        );
    }
}