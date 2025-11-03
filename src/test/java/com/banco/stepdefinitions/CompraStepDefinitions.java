package com.banco.stepdefinitions;

import static org.hamcrest.Matchers.equalTo;

import com.banco.hooks.AbrirNavegador;
import com.banco.questions.MensajeConfirmacionCompra;
import com.banco.tasks.AgregarProducto;
import com.banco.tasks.CompletarCompra;
import com.banco.tasks.IniciarSesion;
import com.banco.util.Constantes;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CompraStepDefinitions {

    @Given("el usuario {string} accede a la web de SauceDemo")
    public void elUsuarioAccedeWebSauceDemo(String username) {
        theActorCalled(username).attemptsTo(
            AbrirNavegador.enLaPagina(Constantes.URL_SAUCEDEMO)
        );
    }

    @When("inicia sesión con la contraseña {string}")
    public void iniciaSesionConContrasena(String password) {
        theActorInTheSpotlight().attemptsTo(
            IniciarSesion.loguearse(theActorInTheSpotlight().getName(), password)
        );
    }

    @And("agrega el producto {string} al carrito")
    public void agregaProductoAlCarrito(String product) {
        theActorInTheSpotlight().attemptsTo(
            AgregarProducto.agregarProducto(product)
        );
    }

    @And("navega al carrito y pulsa el botón \"Checkout\"")
    public void navegaAlCarritoYPulsaCheckout() {
        System.out.println("Navegando al carrito y haciendo clic en Checkout");
    }

    @And("completa los datos de envío: {string}, {string} y {string}")
    public void completaDatosEnvio(String firstName, String lastName, String zipCode) {
        theActorInTheSpotlight().attemptsTo(
            CompletarCompra.completarCompra(firstName, lastName, zipCode)
        );
    }

    @And("confirma los datos en la página de resumen")
    public void confirmaDatosEnResumen() {
        System.out.println("Confirmando datos en la pagina de resumen");
    }

    @And("finaliza la compra")
    public void finalizaLaCompra() {
        System.out.println(" Finalizando compra");
    }

    @Then("se verifica el mensaje de confirmación {string}")
    public void verificaMensajeConfirmacion(String confirmationMessage) {
        theActorInTheSpotlight().should(
            seeThat(MensajeConfirmacionCompra.esVisible(), equalTo(confirmationMessage))
        );
    }
}
