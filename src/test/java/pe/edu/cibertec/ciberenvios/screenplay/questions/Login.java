package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import java.util.stream.Stream;

public class Login {

    public static Question<String> titulo() {
        return Text.of(LoginPage.TITULO).describedAs("el título del login");
    }

    /** Devuelve el texto del primer mensaje de error visible (usuario, contraseña o credenciales). */
    public static Question<String> mensajeDeError() {
        return Question.about("el mensaje de error del login").answeredBy(actor ->
                Stream.of(LoginPage.ERROR_USUARIO, LoginPage.ERROR_CLAVE, LoginPage.ERROR_LOGIN)
                        .flatMap(error -> error.resolveAllFor(actor).stream())
                        .filter(WebElementFacade::isCurrentlyVisible)
                        .map(WebElementFacade::getText)
                        .findFirst()
                        .orElse("(no hay mensaje de error visible)")
        );
    }
}
