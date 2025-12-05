package com.co.mendoza.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ConsultarVideo {
    public static final Target CAMPO_BUSCAR = Target.the("Campo Buscar")
            .locatedBy("//input[@name='search_query']");

    public static final Target BTN_BUSCAR = Target.the("Botón Buscar")
            .locatedBy("//button[@aria-label='Search']");

    public static final Target PRIMER_VIDEO = Target.the("primer video de la lista")
            .locatedBy("(//ytd-video-renderer//a[@id='video-title'])[1]");

    public static final Target VIDEO_PLAYER = Target.the("reproductor de video")
            .located(By.cssSelector("ytd-player"));

}
