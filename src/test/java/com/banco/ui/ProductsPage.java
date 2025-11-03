package com.banco.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ProductsPage {
    public static final Target CART_BUTTON = Target.the("botón del carrito").located(By.className("shopping_cart_link"));
}
