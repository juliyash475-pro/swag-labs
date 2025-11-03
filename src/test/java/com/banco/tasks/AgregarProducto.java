package com.banco.tasks;

import com.banco.ui.ProductsPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AgregarProducto implements Task {
    private final String producto;

    public AgregarProducto(String producto) {
        this.producto = producto;
    }

    public static AgregarProducto alCarrito(String producto) {
        return instrumented(AgregarProducto.class, producto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        By botonAgregar = By.xpath("//div[text()='" + producto + "']/ancestor::div[@class='inventory_item']//button");
        actor.attemptsTo(
            Click.on(botonAgregar),
            Click.on(ProductsPage.CART_BUTTON)
        );
    }
}
