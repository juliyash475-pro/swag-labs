package com.banco.questions;

import com.banco.ui.ConfirmationPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class MensajeConfirmacion implements Question<String> {
    public static MensajeConfirmacion es() {
        return new MensajeConfirmacion();
    }

    @Override
    public String answeredBy(Actor actor) {
        return ConfirmationPage.CONFIRMATION_MESSAGE.resolveFor(actor).getText();
    }
}
