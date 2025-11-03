package com.banco.stepdefinitions;

import com.banco.questions.MensajeConfirmacion;
import com.banco.tasks.*;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class CompraStepDefinitions {

    @Dado("el usuario accede a la web de SauceDemo")
    public void accederALaWeb() {
        OnStage.theActorCalled("Usuario").wasAbleTo(Navegar.aLaPagina());
    }

    @Cuando("inicia sesión con usuario {string} y contraseña {string}")
    public void iniciarSesion(String usuario, String clave) {
        OnStage.theActorInTheSpotlight().attemptsTo(IniciarSesion.con(usuario, clave));
    }

    @Cuando("agrega el producto {string} al carrito")
    public void agregarProducto(String producto) {
        OnStage.theActorInTheSpotlight().attemptsTo(AgregarProducto.alCarrito(producto));
    }

    @Cuando("completa el proceso de compra")
    public void completarCompra() {
        OnStage.theActorInTheSpotlight().attemptsTo(CompletarCompra.exitosa());
    }

    @Entonces("debería ver el mensaje {string}")
    public void verificarMensaje(String mensajeEsperado) {
        OnStage.theActorInTheSpotlight().should(seeThat(MensajeConfirmacion.es(), equalTo(mensajeEsperado)));
    }
}
