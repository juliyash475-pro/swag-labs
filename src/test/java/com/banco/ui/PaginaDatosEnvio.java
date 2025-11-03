package com.banco.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaDatosEnvio {
    public static final Target CAMPO_FIRST_NAME = Target.the("campo de primer nombre")
            .locatedBy("#first-name");
    public static final Target CAMPO_LAST_NAME = Target.the("campo de apellido")
            .locatedBy("#last-name");
    public static final Target CAMPO_ZIP_POSTAL_CODE = Target.the("campo de código postal")
            .locatedBy("#postal-code");
    public static final Target BOTON_CONTINUE = Target.the("botón continuar")
            .locatedBy("#continue");
}
