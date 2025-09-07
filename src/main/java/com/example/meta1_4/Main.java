package com.example.meta1_4;

public class Main {
    public static void main(String[] args) {
        // Configuración desde sistema externo
        String plataforma = "email"; // email, sms, push
        String proveedor = "sendgrid"; // sendgrid, twilio, firebase

        NotificacionFactory factory = obtenerFactory(plataforma, proveedor);

        SistemaNotificaciones sistema = new SistemaNotificaciones(factory);
        sistema.inicializar();

        // Configurar con parámetros específicos
        String[] configEmail = {"SG-123456", "miempresa.com"};
        sistema.configurarSistema(configEmail);

        System.out.println("\n=== Probando Plantilla ===");
        sistema.probarPlantilla("Su pedido ha sido enviado");

        System.out.println("\n=== Enviando Notificación ===");
        sistema.enviarNotificacion("cliente@email.com", "Su orden #1234 está lista");
    }

    private static NotificacionFactory obtenerFactory(String plataforma, String proveedor) {
        switch (plataforma + "-" + proveedor) {
            case "email-sendgrid":
                return new SendGridFactory();
            case "sms-twilio":
                return new TwilioFactory();
            case "push-firebase":
                return new FirebaseFactory();
            default:
                throw new IllegalArgumentException("Combinación no soportada, cambiando de proveedor");
        }
    }
}

