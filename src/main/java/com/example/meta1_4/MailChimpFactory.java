package com.example.meta1_4;

public class MailChimpFactory implements NotificacionFactory{
    @Override
    public Notificador crearNotificador(){
        return new MailChimpNotificador();
    }

    @Override
    public Configurador crearConfigurador(){
        return new MailChimpConfigurador();
    }

    @Override
    public Plantilla crearPlantilla(){
        return new MailChimpPlantilla();
    }
}
