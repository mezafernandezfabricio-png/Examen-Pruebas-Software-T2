package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.tasks.IniciarSesionComo;
import edu.pe.cibertec.screenplay.ui.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;

public class LoginStepDefinitions {

    @Given("the user navigates to the login page")
    public void theUserNavigatesToTheLoginPage() {
        OnStage.theActorCalled("Jose Fabricio").attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/index.php?route=account/login")
        );
    }

    @When("the user enters email {string} and password {string}")
    public void theUserEntersEmailAndPassword(String email, String password) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                IniciarSesionComo.conCredenciales(email, password)
        );
    }

    @When("clicks on the login button")
    public void clicksOnTheLoginButton() {
    }

    @Then("the user should see the name {string} in the page header")
    public void theUserShouldSeeTheName(String name) {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(LoginPage.CABECERA_CUENTA).isDisplayed()
        );
    }
}