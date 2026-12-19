package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import pe.edu.cibertec.ciberenvios.screenplay.models.DatosEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RegistrarEnvio implements Task {

    private final DatosEnvio datos;

    public RegistrarEnvio(DatosEnvio datos) {
        this.datos = datos;
    }

    public static RegistrarEnvio con(DatosEnvio datos) {
        return instrumented(RegistrarEnvio.class, datos);
    }

    @Override
    @Step("{0} registra un envío")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(InicioPage.ENVIAR_PAQUETE),
                CompletarPaquete.con(datos),
                CompletarDestinatario.con(datos),
                PagarEnvio.con(datos)
        );
    }
}
