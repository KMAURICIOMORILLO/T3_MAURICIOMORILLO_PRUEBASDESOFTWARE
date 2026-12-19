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

/** Paso 2 del registro: destinatario y entrega. */
public class CompletarDestinatario implements Task {

    private final DatosEnvio datos;

    public CompletarDestinatario(DatosEnvio datos) {
        this.datos = datos;
    }

    public static CompletarDestinatario con(DatosEnvio datos) {
        return instrumented(CompletarDestinatario.class, datos);
    }

    @Override
    @Step("{0} completa los datos del destinatario")
    public <T extends Actor> void performAs(T actor) {
        String idEntrega = RegistrarPage.idEntrega(datos.entrega());
        actor.attemptsTo(
                WaitUntil.the(RegistrarPage.DESTINATARIO, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(datos.destinatario()).into(RegistrarPage.DESTINATARIO),
                Enter.theValue(datos.dni()).into(RegistrarPage.DNI),
                Enter.theValue(datos.celular()).into(RegistrarPage.CELULAR),
                OcultarTeclado.siEstaVisible(),
                DesplazarHasta.elId(idEntrega),
                Click.on(RegistrarPage.opcion(idEntrega))
        );

        // El campo de dirección solo aparece al elegir la entrega a domicilio.
        if (datos.esDomicilio()) {
            actor.attemptsTo(
                    WaitUntil.the(RegistrarPage.DIRECCION, isVisible()).forNoMoreThan(10).seconds(),
                    Enter.theValue(datos.direccion()).into(RegistrarPage.DIRECCION),
                    OcultarTeclado.siEstaVisible()
            );
        }

        actor.attemptsTo(
                DesplazarHasta.elId("btn_continuar"),
                Click.on(RegistrarPage.CONTINUAR)
        );
    }
}
