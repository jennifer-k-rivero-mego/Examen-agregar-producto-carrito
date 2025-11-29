package com.store.questions;

import com.store.ui.CartScreen;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

import java.util.ArrayList;
import java.util.List;

public class CurrentProduct implements Question<String> {

    private final Target productsTarget;

    private CurrentProduct(Target productsTarget) {
        this.productsTarget = productsTarget;
    }

    public static CurrentProduct inTheCart() {
        return new CurrentProduct(CartScreen.PRODUCT_NAME_IN_CART);
    }

    @Override
    public String answeredBy(Actor actor) {

        List<WebElementFacade> elements = productsTarget.resolveAllFor(actor);

        List<String> names = new ArrayList<>();

        for (WebElementFacade element : elements) {
            if (element == null) {
                continue;
            }

            String text = element.getText();
            if (text != null) {
                text = text.trim();
                if (!text.isEmpty()) {
                    names.add(text);
                }
            }
        }

        System.out.println("Textos encontrados en el carrito: " + names);

        if (names.isEmpty()) {
            return "";
        }

        return String.join(" | ", names);
    }
}
