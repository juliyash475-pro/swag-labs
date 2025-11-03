package com.banco.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaCarrito {
    public static final Target PRODUCTO_BACKPACK_EN_CARRITO = Target.the("producto Sauce Labs Backpack en el carrito")
            .locatedBy("//div[@class='inventory_item_name' and text()='Sauce Labs Backpack']");
    public static final Target BOTON_CHECKOUT = Target.the("botón de checkout")
            .locatedBy("#checkout");
}
