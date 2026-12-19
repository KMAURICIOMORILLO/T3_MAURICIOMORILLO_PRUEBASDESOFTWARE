package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;
import pe.edu.cibertec.ciberenvios.screenplay.utils.Textos;

public class RegistrarPage {

    // Paso 1: paquete
    public static final Target DESTINO = Target.the("lista de destinos")
            .located(AppiumBy.id("spn_destino"));

    /** Cada ciudad de la lista desplegable; se usa con .of("Cusco"). */
    public static final Target OPCION_DESTINO = Target.the("destino {0}")
            .locatedBy("//*[contains(@resource-id,'lbl_spinner_opcion') and @text='{0}']");

    public static final Target PESO = Target.the("campo peso")
            .located(AppiumBy.id("inp_peso"));

    // Paso 2: destinatario
    public static final Target DESTINATARIO = Target.the("campo destinatario")
            .located(AppiumBy.id("inp_destinatario"));

    public static final Target DNI = Target.the("campo DNI")
            .located(AppiumBy.id("inp_dni"));

    public static final Target CELULAR = Target.the("campo celular")
            .located(AppiumBy.id("inp_celular"));

    public static final Target DIRECCION = Target.the("campo dirección")
            .located(AppiumBy.id("inp_direccion"));

    // Paso 3: pago
    public static final Target TOTAL = Target.the("total del resumen")
            .located(AppiumBy.id("lbl_resumen_total"));

    public static final Target CUPON = Target.the("campo cupón")
            .located(AppiumBy.id("inp_cupon"));

    public static final Target APLICAR_CUPON = Target.the("botón aplicar cupón")
            .located(AppiumBy.id("btn_aplicar"));

    public static final Target CUPON_APLICADO = Target.the("mensaje de cupón aplicado")
            .located(AppiumBy.id("lbl_cupon_aplicado"));

    /** Es el mismo botón en los tres pasos: dice Continuar y en el último, Pagar. */
    public static final Target CONTINUAR = Target.the("botón continuar / pagar")
            .located(AppiumBy.id("btn_continuar"));

    public static final Target ACEPTAR_DIALOGO = Target.the("botón Aceptar del diálogo")
            .located(AppiumBy.id("android:id/button1"));

    // Las opciones (servicio, entrega y pago) se eligen por su id.
    public static Target opcion(String id) {
        return Target.the("opción " + id).located(AppiumBy.id(id));
    }

    public static String idServicio(String servicio) {
        String s = Textos.normalizar(servicio);
        if (s.contains("expr")) return "opc_expres";
        if (s.contains("estandar")) return "opc_estandar";
        throw new IllegalArgumentException("Servicio desconocido: " + servicio);
    }

    public static String idEntrega(String entrega) {
        String s = Textos.normalizar(entrega);
        if (s.contains("domicilio")) return "opc_domicilio";
        if (s.contains("agencia")) return "opc_agencia";
        throw new IllegalArgumentException("Entrega desconocida: " + entrega);
    }

    public static String idPago(String pago) {
        String s = Textos.normalizar(pago);
        if (s.contains("yape")) return "opc_yape";
        if (s.contains("tarjeta")) return "opc_tarjeta";
        if (s.contains("efectivo")) return "opc_efectivo";
        throw new IllegalArgumentException("Método de pago desconocido: " + pago);
    }
}
