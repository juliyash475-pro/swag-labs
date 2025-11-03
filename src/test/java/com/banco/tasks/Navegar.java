package com.banco.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

public class Navegar {
    public static Task aLaPagina() {
        return Task.where("{0} navega a SauceDemo",
                Open.url("https://www.saucedemo.com/")
        );
    }
}
