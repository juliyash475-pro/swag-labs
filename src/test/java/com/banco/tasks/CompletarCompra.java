package com.banco.tasks;

import com.banco.ui.CartPage;
import com.banco.ui.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class CompletarCompra implements Task {

    public static CompletarCompra exitosa() {
        return instrumented(CompletarCompra.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Click.on(CartPage.CHECKOUT_BUTTON),
            Enter.theValue("Julian").into(CheckoutPage.FIRST_NAME),
            Enter.theValue("Rodriguez").into(CheckoutPage.LAST_NAME),
            Enter.theValue("12345").into(CheckoutPage.POSTAL_CODE),
            Click.on(CheckoutPage.CONTINUE_BUTTON),
            Click.on(CheckoutPage.FINISH_BUTTON)
        );
    }
}
