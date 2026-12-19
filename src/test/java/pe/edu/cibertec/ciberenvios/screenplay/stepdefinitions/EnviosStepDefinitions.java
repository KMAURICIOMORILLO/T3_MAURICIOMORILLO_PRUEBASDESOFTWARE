package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.models.DatosEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Constancia;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Detalle;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.GuardarCodigo;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IrAlInicio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EnviosStepDefinitions {

    @Given("que {actor} ingresó a CiberEnvíos")
    public void ingresoACiberEnvios(Actor actor) {
        actor.attemptsTo(
                AbrirCiberEnvios.enElLogin(),
                IniciarSesion.con("ana", "Cibertec123"),
                WaitUntil.the(InicioPage.BIENVENIDA, isVisible()).forNoMoreThan(15).seconds()
        );
    }

    @When("registra un envío con los siguientes datos")
    public void registraUnEnvio(DataTable tabla) {
        DatosEnvio datos = DatosEnvio.desde(tabla.asMap(String.class, String.class));
        theActorInTheSpotlight().attemptsTo(RegistrarEnvio.con(datos));
    }

    @Then("debería recibir una constancia por {string}")
    public void deberiaRecibirUnaConstanciaPor(String monto) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(ConstanciaPage.TITULO, isVisible()).forNoMoreThan(20).seconds(),
                Ensure.that(Constancia.titulo()).isEqualTo("Envío registrado"),
                Ensure.that(Constancia.monto()).isEqualTo(monto),
                GuardarCodigo.delaConstancia()
        );
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaElEnvioConElCodigoRecibido() {
        Actor actor = theActorInTheSpotlight();
        String codigo = actor.recall(GuardarCodigo.CLAVE);
        actor.attemptsTo(
                IrAlInicio.desdeLaConstancia(),
                RastrearEnvio.con(codigo)
        );
    }

    @Then("el envío debería estar {string}")
    public void elEnvioDeberiaEstar(String estado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetallePage.ESTADO, isVisible()).forNoMoreThan(15).seconds(),
                Ensure.that(Detalle.estado()).isEqualTo(estado)
        );
    }

    @Then("el detalle debería mostrar el código de la constancia")
    public void elDetalleDeberiaMostrarElCodigo() {
        Actor actor = theActorInTheSpotlight();
        String codigoEsperado = actor.recall(GuardarCodigo.CLAVE);
        actor.attemptsTo(Ensure.that(Detalle.codigo()).isEqualTo(codigoEsperado));
    }

    @Then("debería ver el mapa de la ruta")
    public void deberiaVerElMapaDeLaRuta() {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(WaitUntil.the(DetallePage.MAPA, isVisible()).forNoMoreThan(10).seconds());
        Boolean visible = actor.asksFor(Detalle.mapaVisible());
        actor.attemptsTo(Ensure.that(visible).isTrue());
    }
}
