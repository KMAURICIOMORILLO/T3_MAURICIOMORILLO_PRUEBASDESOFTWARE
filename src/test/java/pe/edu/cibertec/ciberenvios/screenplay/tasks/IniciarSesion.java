package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class IniciarSesion implements Task {

    private final String usuario;
    private final String clave;

    public IniciarSesion(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

    public static IniciarSesion con(String usuario, String clave) {
        return instrumented(IniciarSesion.class, usuario, clave);
    }

    @Override
    @Step("{0} inicia sesión con el usuario '#usuario' y la contraseña '#clave'")
    public <T extends Actor> void performAs(T actor) {
        // Los campos empiezan vacíos (Appium borra los datos de la app en cada escenario),
        // así que un valor vacío simplemente no se escribe.
        if (!usuario.isEmpty()) {
            actor.attemptsTo(Enter.theValue(usuario).into(LoginPage.USUARIO));
        }
        if (!clave.isEmpty()) {
            actor.attemptsTo(Enter.theValue(clave).into(LoginPage.CLAVE));
        }
        actor.attemptsTo(
                OcultarTeclado.siEstaVisible(),
                Click.on(LoginPage.INGRESAR)
        );
    }
}
