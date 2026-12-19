package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Constancia;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Lee el código de la constancia y lo guarda en la memoria del actor (remember). */
public class GuardarCodigo implements Task {

    public static final String CLAVE = "codigoEnvio";

    public static GuardarCodigo delaConstancia() {
        return instrumented(GuardarCodigo.class);
    }

    @Override
    @Step("{0} guarda el código de la constancia")
    public <T extends Actor> void performAs(T actor) {
        String codigo = actor.asksFor(Constancia.codigo());
        actor.remember(CLAVE, codigo);
    }
}
