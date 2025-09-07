package com.example.meta1_4;

// Notificador.java
public interface Notificador {
    void enviar(String destinatario, String mensaje);
    boolean verificarConexion();
}

