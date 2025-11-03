package com.banco.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaCatalogo {
    public static final Target BOTON_ADD_TO_CART_BACKPACK = Target.the("botón para agregar Sauce Labs Backpack al carrito")
            .locatedBy("#add-to-cart-sauce-labs-backpack");
    public static final Target ICONO_CARRITO_COMPRAS = Target.the("icono del carrito de compras")
            .locatedBy(".shopping_cart_link");
}

