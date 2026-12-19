package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Presiona Anular en un envío que no se puede anular. La app no abre el diálogo:
 * muestra el mensaje de error debajo del detalle.
 */
public class IntentarAnularEnvio implements Task {

    public static IntentarAnularEnvio desdeElDetalle() {
        return instrumented(IntentarAnularEnvio.class);
    }

    @Override
    @Step("{0} intenta anular el envío")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DetallePage.ANULAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(DetallePage.ANULAR)
        );
    }
}
