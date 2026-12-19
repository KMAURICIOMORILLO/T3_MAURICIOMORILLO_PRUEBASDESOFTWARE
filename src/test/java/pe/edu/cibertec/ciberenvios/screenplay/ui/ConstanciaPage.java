package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class ConstanciaPage {

    public static final Target TITULO = Target.the("título de la constancia")
            .located(AppiumBy.id("lbl_envio_registrado"));

    public static final Target CODIGO = Target.the("código del envío en la constancia")
            .located(AppiumBy.id("lbl_codigo"));

    public static final Target MONTO = Target.the("monto de la constancia")
            .located(AppiumBy.id("lbl_monto"));

    public static final Target IR_INICIO = Target.the("botón ir al inicio")
            .located(AppiumBy.id("btn_ir_inicio"));
}
