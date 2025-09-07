package com.example.meta1_4;

public class TwilioNotificador implements Notificador{

    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[Twilio] Enviando sms a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Sms enviado exitosamente via Twilio");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[Twilio] Verificando conexión API...");
        return true;
    }
}
