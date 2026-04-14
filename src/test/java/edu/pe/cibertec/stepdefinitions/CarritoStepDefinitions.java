package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.tasks.AgregarAlCarrito;
import edu.pe.cibertec.screenplay.ui.CarritoPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;

public class CarritoStepDefinitions {

    @When("the user adds the product {string} to the cart")
    public void theUserAddsTheProductToTheCart(String producto) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarAlCarrito.elProducto(producto)
        );
    }

    @Then("the cart should show {string}")
    public void theCartShouldShow(String cartText) {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(CarritoPage.TEXTO_CARRITO).text().contains(cartText)
        );
    }

    @When("navigates to the cart")
    public void navigatesToTheCart() {
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(CarritoPage.TEXTO_CARRITO),
                Click.on(CarritoPage.VER_CARRITO)
        );
    }

    @Then("the user should see the product {string} in the cart list")
    public void theUserShouldSeeTheProductInTheCartList(String p) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(CarritoPage.LISTA_PRODUCTOS).textValues().contains(p)
        );
    }
}