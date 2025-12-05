package com.co.mendoza.tasks.formatopagina;


import net.serenitybdd.core.environment.ConfiguredEnvironment;
import net.serenitybdd.core.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.thucydides.core.annotations.Step;
import net.thucydides.core.util.EnvironmentVariables;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class OpenUrl implements Task {

    private final String url;
    private final EnvironmentVariables environmentVariables;

    public OpenUrl(String url) {
        this.url = url;
        this.environmentVariables = ConfiguredEnvironment.getEnvironmentVariables();
    }

    public static Task abrirYoutube() {
        String url = "principal.url";
        return instrumented(OpenUrl.class, url);
    }

    @Override
    @Step("{0} Inicia la página #url")
    public <T extends Actor> void performAs(T actor) {

        String targetUrl = EnvironmentSpecificConfiguration.from(environmentVariables).getProperty(url);

        if (targetUrl == null) {
            throw new IllegalArgumentException("URL not found in environment variables: " + url);
        } else {
            actor.attemptsTo(Open.url(targetUrl));
        }
    }
}


