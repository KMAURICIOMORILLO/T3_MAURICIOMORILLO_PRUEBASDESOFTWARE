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
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/** Paso 3 del registro: cupón, método de pago y confirmación del diálogo. */
public class PagarEnvio implements Task {

    private final DatosEnvio datos;

    public PagarEnvio(DatosEnvio datos) {
        this.datos = datos;
    }

    public static PagarEnvio con(DatosEnvio datos) {
        return instrumented(PagarEnvio.class, datos);
    }

    @Override
    @Step("{0} paga el envío")
    public <T extends Actor> void performAs(T actor) {
        String idPago = RegistrarPage.idPago(datos.pago());
        actor.attemptsTo(WaitUntil.the(RegistrarPage.TOTAL, isVisible()).forNoMoreThan(10).seconds());

        if (datos.tieneCupon()) {
            actor.attemptsTo(
                    DesplazarHasta.elId("inp_cupon"),
                    Enter.theValue(datos.cupon()).into(RegistrarPage.CUPON),
                    OcultarTeclado.siEstaVisible(),
                    Click.on(RegistrarPage.APLICAR_CUPON),
                    WaitUntil.the(RegistrarPage.CUPON_APLICADO, isPresent()).forNoMoreThan(10).seconds()
            );
        }

        actor.attemptsTo(
                DesplazarHasta.elId(idPago),
                Click.on(RegistrarPage.opcion(idPago)),
                DesplazarHasta.elId("btn_continuar"),
                Click.on(RegistrarPage.CONTINUAR),
                // Al pagar, la app pide confirmar el registro.
                WaitUntil.the(RegistrarPage.ACEPTAR_DIALOGO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistrarPage.ACEPTAR_DIALOGO)
        );
    }
}
