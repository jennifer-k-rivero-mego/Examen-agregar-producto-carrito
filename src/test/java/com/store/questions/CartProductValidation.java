package com.store.questions;

import com.store.ui.CartScreen;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import java.util.List;

public class CartProductValidation {

    public static Question<Boolean> hasProductWithQuantity(String expectedName, int expectedQty) {

        return new Question<Boolean>() {
            @Override
            public Boolean answeredBy(Actor actor) {
                List<WebElementFacade> nameElements =
                        CartScreen.PRODUCT_NAME_IN_CART.resolveAllFor(actor);
                List<WebElementFacade> quantityElements =
                        CartScreen.PRODUCT_QUANTITY_IN_CART.resolveAllFor(actor);
                int size = Math.min(nameElements.size(), quantityElements.size());
                System.out.println("Nombres encontrados: ");
                for (WebElementFacade e : nameElements) {
                    System.out.println(" - " + e.getText());
                }
                System.out.println("Cantidades encontradas: ");
                for (WebElementFacade e : quantityElements) {
                    System.out.println(" - " + e.getText());
                }
                for (int i = 0; i < size; i++) {

                    String name = nameElements.get(i).getText();
                    String qtyText = quantityElements.get(i).getText();

                    if (name == null || qtyText == null) {
                        continue;
                    }

                    name = name.trim();
                    qtyText = qtyText.trim();

                    int qty;
                    try {
                        qty = Integer.parseInt(qtyText);
                    } catch (NumberFormatException e) {
                        continue;
                    }

                    if (name.equalsIgnoreCase(expectedName.trim()) && qty == expectedQty) {
                        return true;
                    }
                }

                return false;
            }
        };
    }
}
