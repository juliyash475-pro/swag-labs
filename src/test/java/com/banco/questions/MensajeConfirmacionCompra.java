package com.banco.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import com.banco.ui.PaginaConfirmacion;

public class MensajeConfirmacionCompra implements Question<String> {

    public static MensajeConfirmacionCompra esVisible() {
        return new MensajeConfirmacionCompra();
    }

    @Override
    public String answeredBy(Actor actor) {
        return PaginaConfirmacion.MENSAJE_COMPRA_EXITOSA.resolveFor(actor).getText();
    }
}
