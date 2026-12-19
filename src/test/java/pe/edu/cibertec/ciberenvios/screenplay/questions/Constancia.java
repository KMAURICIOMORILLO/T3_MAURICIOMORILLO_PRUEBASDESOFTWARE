package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.utils.Textos;

public class Constancia {

    public static Question<String> titulo() {
        return Text.of(ConstanciaPage.TITULO).describedAs("el título de la constancia");
    }

    public static Question<String> monto() {
        Question<String> monto = Text.of(ConstanciaPage.MONTO).describedAs("el monto de la constancia");
        return Question.about("el monto de la constancia")
                .answeredBy(actor -> monto.answeredBy(actor).trim());
    }

    public static Question<String> codigo() {
        Question<String> texto = Text.of(ConstanciaPage.CODIGO).describedAs("el código de la constancia");
        return Question.about("el código de la constancia")
                .answeredBy(actor -> Textos.codigoDe(texto.answeredBy(actor)));
    }
}
