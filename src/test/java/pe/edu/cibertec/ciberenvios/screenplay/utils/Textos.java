package pe.edu.cibertec.ciberenvios.screenplay.utils;

import java.text.Normalizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Textos {

    private static final Pattern CODIGO = Pattern.compile("ENV-\\d+");

    private Textos() {
    }

    /** Minúsculas y sin tildes, para comparar etiquetas del feature con las opciones de la app. */
    public static String normalizar(String texto) {
        String sinTildes = Normalizer.normalize(texto, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
        return sinTildes.trim().toLowerCase();
    }

    /** Devuelve el código del envío (ENV-123456) aunque el texto de la pantalla traiga algo más. */
    public static String codigoDe(String texto) {
        Matcher m = CODIGO.matcher(texto);
        return m.find() ? m.group() : texto.trim();
    }
}
