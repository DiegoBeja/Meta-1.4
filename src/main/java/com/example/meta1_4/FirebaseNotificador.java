package com.example.meta1_4;

public class FirebaseNotificador implements Notificador{
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[Firebase] Enviando push a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Push enviado exitosamente via Firebase");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[Firebase] Verificando conexión API...");
        return true;
    }
}
