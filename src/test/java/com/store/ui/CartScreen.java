package com.store.ui;

import net.serenitybdd.screenplay.targets.Target;
import io.appium.java_client.AppiumBy;

public class CartScreen {

    public static final Target PRODUCT_NAME_IN_CART = Target.the("nombre del producto en el carrito")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/titleTV"));

    public static final Target PRODUCT_QUANTITY_IN_CART = Target.the("cantidad del producto en el carrito")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/noTV"));
}
