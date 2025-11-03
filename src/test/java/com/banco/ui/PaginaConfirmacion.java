package com.banco.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaConfirmacion {
    public static final Target MENSAJE_COMPRA_EXITOSA = Target.the("mensaje de compra exitosa")
            .locatedBy("//h2[text()='THANK YOU FOR YOUR ORDER']");
}
