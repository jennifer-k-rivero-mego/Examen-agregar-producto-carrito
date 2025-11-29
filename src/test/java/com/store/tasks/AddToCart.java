package com.store.tasks;

import com.store.ui.ProductsScreen;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.ensure.Ensure;



import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AddToCart implements Task {

    private final int quantity;
    private final String productName;

    public AddToCart(int quantity, String productName) {
        this.quantity = quantity;
        this.productName = productName;
    }

    public static AddToCart of(int quantity, String productName) {
        return Instrumented
                .instanceOf(AddToCart.class)
                .withProperties(quantity, productName);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        AppiumDriver driver = (AppiumDriver) BrowseTheWeb.as(actor).getDriver();

        Target productImage = ProductsScreen.productImageByName(productName);

        actor.attemptsTo(
                WaitUntil.the(productImage, isVisible())
                        .forNoMoreThan(20).seconds(),
                Click.on(productImage)
        );

        String scrollToBottom =
                "new UiScrollable(new UiSelector().scrollable(true))"
                        + ".scrollToEnd(10);";

        driver.findElement(AppiumBy.androidUIAutomator(scrollToBottom));

        if (quantity > 1) {
            for (int i = 1; i < quantity; i++) {
                actor.attemptsTo(
                        Click.on(ProductsScreen.BTN_INCREASE_QUANTITY)
                );
            }
        }

        actor.attemptsTo(
                Ensure.that(ProductsScreen.DETAIL_QUANTITY_LABEL)
                        .text()
                        .isEqualTo(String.valueOf(quantity))
        );

        actor.attemptsTo(
                WaitUntil.the(ProductsScreen.BTN_ADD_TO_CART, isVisible())
                        .forNoMoreThan(20).seconds(),
                Click.on(ProductsScreen.BTN_ADD_TO_CART)
        );

        actor.attemptsTo(
                Click.on(ProductsScreen.CART_ICON)
        );
    }
}
