package com.store.utils;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.openqa.selenium.WebDriver;

public class ScreenplayHelper {

    public static void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    public static Actor theActorCalled(String name, WebDriver driver) {
        Actor actor = OnStage.theActorCalled(name);
        actor.can(BrowseTheWeb.with(driver));
        return actor;
    }
}
