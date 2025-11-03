package com.banco.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.Tasks;
import com.banco.ui.PaginaLogin;

public class IniciarSesion implements Task {

    private final String username;
    private final String password;

    public IniciarSesion(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public static IniciarSesion loguearse(String username, String password) {
        return Tasks.instrumented(IniciarSesion.class, username, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Enter.theValue(username).into(PaginaLogin.CAMPO_USERNAME),
            Enter.theValue(password).into(PaginaLogin.CAMPO_PASSWORD),
            Click.on(PaginaLogin.BOTON_LOGIN)
        );
    }
}
