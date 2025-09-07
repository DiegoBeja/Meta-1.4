package com.example.meta1_4;

public interface NotificacionFactory {
    Notificador crearNotificador();
    Configurador crearConfigurador();
    Plantilla crearPlantilla();
}
