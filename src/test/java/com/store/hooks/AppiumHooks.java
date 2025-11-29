package com.store.hooks;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import java.net.MalformedURLException;
import java.net.URL;

public class AppiumHooks {

    private static AppiumDriver driver;

    @Before(order = 0)
    public void setUp() throws MalformedURLException {
        OnStage.setTheStage(new OnlineCast());
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("AM4U9X4307G04788");
        options.setPlatformName("Android");
        options.setPlatformVersion("14");
        options.setApp("C:\\Users\\PC TEC IMPORT\\Documents\\automatizacion mobile\\practica\\mobile-shopping-project-updated\\mobile-shopping-project\\apps\\android\\mda-2.0.2-23.apk");
        options.setAppPackage("com.saucelabs.mydemoapp.android");
        options.setAppActivity("com.saucelabs.mydemoapp.android.view.activities.SplashActivity");
        options.autoGrantPermissions();
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options);
    }

    public static AppiumDriver getDriver() {
        return driver;
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
