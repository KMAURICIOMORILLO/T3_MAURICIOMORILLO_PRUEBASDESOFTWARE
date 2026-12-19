package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Inicio;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Login;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LoginStepDefinitions {

    @When("{actor} inicia sesión con el usuario {string} y la contraseña {string}")
    public void iniciaSesion(Actor actor, String usuario, String clave) {
        actor.attemptsTo(IniciarSesion.con(usuario, clave));
    }

    @Then("debería ver en el inicio el saludo {string}")
    public void deberiaVerElSaludo(String saludo) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(InicioPage.BIENVENIDA, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(Inicio.saludo()).isEqualTo(saludo)
        );
    }

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.mensajeDeError()).isEqualTo(mensaje)
        );
    }

    @Then("debería seguir en el login")
    public void deberiaSeguirEnElLogin() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.titulo()).isEqualTo("Ingresa a tu cuenta")
        );
    }
}
