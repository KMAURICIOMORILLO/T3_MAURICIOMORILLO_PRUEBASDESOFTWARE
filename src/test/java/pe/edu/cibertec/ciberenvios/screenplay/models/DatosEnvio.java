package pe.edu.cibertec.ciberenvios.screenplay.models;

import pe.edu.cibertec.ciberenvios.screenplay.utils.Textos;

import java.util.Map;

public record DatosEnvio(String destino, String peso, String servicio, String destinatario,
                         String dni, String celular, String entrega, String direccion,
                         String cupon, String pago) {

    public static DatosEnvio desde(Map<String, String> datos) {
        return new DatosEnvio(
                valor(datos, "destino"), valor(datos, "peso"), valor(datos, "servicio"),
                valor(datos, "destinatario"), valor(datos, "dni"), valor(datos, "celular"),
                valor(datos, "entrega"), valor(datos, "direccion"), valor(datos, "cupon"),
                valor(datos, "pago"));
    }

    private static String valor(Map<String, String> datos, String clave) {
        String valor = datos.get(clave);
        return valor == null ? "" : valor.trim();
    }

    public boolean esDomicilio() {
        return Textos.normalizar(entrega).contains("domicilio");
    }

    public boolean tieneCupon() {
        return !cupon.isEmpty();
    }
}
