package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;
import pe.edu.cibertec.ciberenvios.screenplay.utils.Textos;

public class Detalle {

    public static Question<String> estado() {
        Question<String> estado = Text.of(DetallePage.ESTADO).describedAs("el estado del envío");
        return Question.about("el estado del envío")
                .answeredBy(actor -> estado.answeredBy(actor).trim());
    }

    public static Question<String> codigo() {
        Question<String> texto = Text.of(DetallePage.CODIGO).describedAs("el código del detalle");
        return Question.about("el código del detalle")
                .answeredBy(actor -> Textos.codigoDe(texto.answeredBy(actor)));
    }

    public static Question<String> mensajeDeAnulacion() {
        Question<String> mensaje = Text.of(DetallePage.ERROR_ANULAR).describedAs("el mensaje de la anulación");
        return Question.about("el mensaje de la anulación")
                .answeredBy(actor -> mensaje.answeredBy(actor).trim());
    }

    public static Question<Boolean> mapaVisible() {
        return Question.about("si el mapa de la ruta está visible").answeredBy(actor ->
                DetallePage.MAPA.resolveAllFor(actor).stream()
                        .anyMatch(WebElementFacade::isCurrentlyVisible)
        );
    }
}
