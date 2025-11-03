package com.banco.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.targets.Target;

public class AgregarProducto implements Task {

    private final String nombreProducto;

    public AgregarProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public static AgregarProducto agregarProducto(String nombreProducto) {
        return Tasks.instrumented(AgregarProducto.class, nombreProducto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Target botonAgregar = Target.the("botón agregar al carrito para " + nombreProducto)
            .locatedBy("//div[text()='" + nombreProducto + "']/ancestor::div[@class='inventory_item']//button[contains(@id,'add-to-cart')]");
        actor.attemptsTo(
            Click.on(botonAgregar)
        );
    }
}
