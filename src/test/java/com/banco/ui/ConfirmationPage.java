package com.banco.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ConfirmationPage {
    public static final Target CONFIRMATION_MESSAGE = Target.the("mensaje de confirmación")
            .located(By.className("complete-header"));
}
