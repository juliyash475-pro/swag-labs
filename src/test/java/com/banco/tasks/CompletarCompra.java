package com.banco.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import com.banco.ui.PaginaCarrito;
import com.banco.ui.PaginaDatosEnvio;
import com.banco.ui.PaginaResumenOrden;

public class CompletarCompra implements Task {

    private final String firstName;
    private final String lastName;
    private final String zipCode;

    public CompletarCompra(String firstName, String lastName, String zipCode) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.zipCode = zipCode;
    }

    public static CompletarCompra completarCompra(String firstName, String lastName, String zipCode) {
        return Tasks.instrumented(CompletarCompra.class, firstName, lastName, zipCode);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Click.on(PaginaCarrito.BOTON_CHECKOUT),
            Enter.theValue(firstName).into(PaginaDatosEnvio.CAMPO_FIRST_NAME),
            Enter.theValue(lastName).into(PaginaDatosEnvio.CAMPO_LAST_NAME),
            Enter.theValue(zipCode).into(PaginaDatosEnvio.CAMPO_ZIP_POSTAL_CODE),
            Click.on(PaginaDatosEnvio.BOTON_CONTINUE),
            Click.on(PaginaResumenOrden.BOTON_FINISH)
        );
    }
}
