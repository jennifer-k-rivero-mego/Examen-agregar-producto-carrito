package com.store.steps;

import com.store.models.Product;
import com.store.questions.CartProductValidation;
import com.store.questions.CurrentProduct;
import com.store.tasks.AddToCart;
import com.store.hooks.AppiumHooks;
import com.store.ui.ProductsScreen;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;

public class ProductSteps {

    private Actor actor;
    private Product expectedProduct;

    @Dado("que el usuario esta en la pantalla de productos")
    public void usuario_esta_en_pantalla_productos() {

        AppiumDriver driver = AppiumHooks.getDriver();

        actor = Actor.named("Jennifer");
        actor.can(BrowseTheWeb.with(driver));

        actor.attemptsTo(
                WaitUntil.the(ProductsScreen.TITLE_PRODUCTS, isVisible())
                        .forNoMoreThan(30).seconds()
        );
    }

    @Cuando("agrega {int} unidades del producto {string} al carrito")
    public void agrega_unidades_del_producto_al_carrito(int unidades, String productName) {

        expectedProduct = new Product(productName);

        actor.attemptsTo(
                AddToCart.of(unidades, productName)
        );
    }

    @Entonces("deberia ver {int} unidades del producto {string} en el carrito de compras")
    public void deberia_ver_unidades_del_producto_en_el_carrito_de_compras(int unidades, String productName) {

        actor.should(
                seeThat(
                        CartProductValidation.hasProductWithQuantity(productName, unidades),
                        is(true)
                )
        );
    }
}
