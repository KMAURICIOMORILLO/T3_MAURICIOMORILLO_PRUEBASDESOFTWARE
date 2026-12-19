package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Detalle;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IntentarAnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Pasos propios de la anulación. El registro, la constancia, el rastreo con el código recibido
 * y la verificación del estado se reutilizan de EnviosStepDefinitions.
 */
public class AnulacionStepDefinitions {

    @When("anula el envío aceptando el diálogo")
    public void anulaElEnvioAceptandoElDialogo() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.aceptandoElDialogo());
    }

    @When("rastrea el envío {string}")
    public void rastreaElEnvio(String codigo) {
        theActorInTheSpotlight().attemptsTo(
                RastrearEnvio.con(codigo),
                WaitUntil.the(DetallePage.ESTADO, isVisible()).forNoMoreThan(15).seconds()
        );
    }

    @When("intenta anular el envío")
    public void intentaAnularElEnvio() {
        theActorInTheSpotlight().attemptsTo(IntentarAnularEnvio.desdeElDetalle());
    }

    @Then("debería ver el mensaje de anulación {string}")
    public void deberiaVerElMensajeDeAnulacion(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetallePage.ERROR_ANULAR, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(Detalle.mensajeDeAnulacion()).isEqualTo(mensaje)
        );
    }

    @Then("el estado del envío debería seguir siendo {string}")
    public void elEstadoDelEnvioDeberiaSeguirSiendo(String estado) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(Detalle.estado()).isEqualTo(estado));
    }
}
