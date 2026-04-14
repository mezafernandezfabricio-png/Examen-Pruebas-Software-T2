package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.tasks.RegistrarseComo;
import edu.pe.cibertec.screenplay.ui.BusquedaPage;
import edu.pe.cibertec.screenplay.ui.LoginPage;
import edu.pe.cibertec.screenplay.ui.RegistroPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;

public class RegistroStepDefinitions {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("the user navigates to the register page")
    public void theUserNavigatesToTheRegisterPage() {
        OnStage.theActorCalled("Jose Fabricio").attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/index.php?route=account/register")
        );
    }

    @When("the user fills the form with first name {string}, last name {string}, email {string}, phone {string} and password {string}")
    public void theUserFillsTheForm(String firstName, String lastName, String email, String phone, String password) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                RegistrarseComo.conDatos(firstName, lastName, email, phone, password)
        );
    }

    @When("accepts the privacy policy")
    public void acceptsThePrivacyPolicy() { }

    @When("clicks on continue")
    public void clicksOnContinue() { }

    @Then("the user should see the message {string}")
    public void theUserShouldSeeTheMessage(String msj) {
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (msj.contains("Created!")) {
            OnStage.theActorInTheSpotlight().attemptsTo(
                    Ensure.that(RegistroPage.MSJ_EXITO).text().isEqualTo(msj)
            );
        }
        else if (msj.contains("Warning")) {
            OnStage.theActorInTheSpotlight().attemptsTo(
                    Ensure.that(LoginPage.ALERTA_ROJA).text().contains(msj)
            );
        }
        else if (msj.contains("search criteria")) {
            OnStage.theActorInTheSpotlight().attemptsTo(
                    Ensure.that(BusquedaPage.MSJ_SIN_RESULTADOS).text().isEqualTo(msj)
            );
        }
    }
}