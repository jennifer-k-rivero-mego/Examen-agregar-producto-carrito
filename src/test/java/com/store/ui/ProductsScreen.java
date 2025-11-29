package com.store.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class ProductsScreen {

    public static final Target TITLE_PRODUCTS = Target.the("título de productos")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/productTV"));

    public static Target productImageByName(String productName) {
        String xpath = "//android.widget.ImageView[@content-desc='"+productName+"']";

        return Target.the("producto " + productName)
                .located(AppiumBy.xpath(xpath));
    }

    public static final Target BTN_ADD_TO_CART = Target.the("botón Add to cart")
            .located(AppiumBy.xpath("//android.widget.Button[@content-desc=\"Tap to add product to cart\"]"));

    public static final Target CART_ICON = Target.the("ícono del carrito")
            .located(AppiumBy.xpath("//android.widget.ImageView[@content-desc=\"Displays number of items in your cart\"]"));

    public static final Target DETAIL_QUANTITY_LABEL = Target.the("cantidad seleccionada en el detalle")
            .located(AppiumBy.xpath("//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/noTV\"]"));

    public static final Target BTN_INCREASE_QUANTITY = Target.the("botón para aumentar cantidad")
            .located(AppiumBy.xpath("//android.widget.ImageView[@content-desc=\"Increase item quantity\"]"));
}
