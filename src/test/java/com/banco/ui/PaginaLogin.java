package com.banco.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaLogin {
    public static final Target CAMPO_USERNAME = Target.the("campo de usuario")
            .locatedBy("#user-name");
    public static final Target CAMPO_PASSWORD = Target.the("campo de contraseña")
            .locatedBy("#password");
    public static final Target BOTON_LOGIN = Target.the("botón de login")
            .locatedBy("#login-button");
}
