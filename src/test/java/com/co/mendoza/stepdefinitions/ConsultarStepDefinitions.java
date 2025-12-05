package com.co.mendoza.stepdefinitions;

import com.co.mendoza.questions.ElementVisible;
import com.co.mendoza.tasks.formatopagina.*;
import com.co.mendoza.tasks.tareascomunes.ClickElement;
import com.co.mendoza.tasks.tareascomunes.EnterText;
import com.co.mendoza.tasks.tareascomunes.WaitFor;
import com.co.mendoza.userinterfaces.ConsultarVideo;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;

public class ConsultarStepDefinitions {

    @Given("que el usuario está en la página de web principal de Youtube")
    public void queElUsuarioEstáEnLaPáginaDeWebPrincipalDeYoutube() {
        theActorCalled("user").wasAbleTo(OpenUrl.abrirYoutube()); //el actor llamado user es capaz de abrir la tarea
    }


    @When("el usuario hace click en el campo buscar")
    public void elUsuarioHaceClickEnElCampoBuscar() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(ConsultarVideo.CAMPO_BUSCAR, false));
    }

    @And("el usuario digita el titulo del video {string}")
    public void elUsuarioDigitaElTituloDelVideo(String NombreVideo) {
        theActorInTheSpotlight().attemptsTo(EnterText.into(ConsultarVideo.CAMPO_BUSCAR, NombreVideo.trim()));
    }

    @And("el usuario hace click en botón buscar")
    public void elUsuarioHaceClickEnBotónBuscar() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(ConsultarVideo.BTN_BUSCAR, false));
        theActorInTheSpotlight().attemptsTo(WaitFor.seconds(10));
    }

    @And("el usuario selecciona el primer video")
    public void elUsuarioSeleccionaElPrimerVideo() {
        theActorInTheSpotlight().attemptsTo(ClickElement.on(ConsultarVideo.PRIMER_VIDEO, false));
        theActorInTheSpotlight().attemptsTo(WaitFor.seconds(10));
    }

    @Then("el usuario visualiza la reproducción del primer video")
    public void elUsuarioVisualizaLaReproducciónDelPrimerVideo() {
        theActorInTheSpotlight().should(seeThat(ElementVisible.isVisible(
                ConsultarVideo.VIDEO_PLAYER), is(true)));

    }
}


