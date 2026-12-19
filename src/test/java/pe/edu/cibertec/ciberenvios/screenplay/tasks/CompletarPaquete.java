package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.DesplazarHasta;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.models.DatosEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistrarPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/** Paso 1 del registro: destino, peso y servicio. */
public class CompletarPaquete implements Task {

    private final DatosEnvio datos;

    public CompletarPaquete(DatosEnvio datos) {
        this.datos = datos;
    }

    public static CompletarPaquete con(DatosEnvio datos) {
        return instrumented(CompletarPaquete.class, datos);
    }

    @Override
    @Step("{0} completa los datos del paquete")
    public <T extends Actor> void performAs(T actor) {
        String idServicio = RegistrarPage.idServicio(datos.servicio());
        actor.attemptsTo(
                WaitUntil.the(RegistrarPage.DESTINO, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(RegistrarPage.DESTINO),
                Click.on(RegistrarPage.OPCION_DESTINO.of(datos.destino())),
                Enter.theValue(datos.peso()).into(RegistrarPage.PESO),
                OcultarTeclado.siEstaVisible(),
                DesplazarHasta.elId(idServicio),
                Click.on(RegistrarPage.opcion(idServicio)),
                DesplazarHasta.elId("btn_continuar"),
                Click.on(RegistrarPage.CONTINUAR)
        );
    }
}
