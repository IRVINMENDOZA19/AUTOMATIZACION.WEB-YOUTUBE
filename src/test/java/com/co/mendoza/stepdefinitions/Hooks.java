package com.co.mendoza.stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.Cast;
import net.serenitybdd.screenplay.actors.OnStage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Hooks {

    private WebDriver driver;

    @Before
    public void setTheStage() {
        // Configuración básica para el navegador (en este caso, Chrome)
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized"); // Abrir navegador maximizado
        driver = new ChromeDriver(options);

        // Configurar el escenario de Serenity
        OnStage.setTheStage(Cast.whereEveryoneCan(BrowseTheWeb.with(driver)));
    }

    @After
    public void tearDown() {
        // Cerrar el navegador después de cada escenario
        if (driver != null) {
            driver.quit();
        }
    }
}
