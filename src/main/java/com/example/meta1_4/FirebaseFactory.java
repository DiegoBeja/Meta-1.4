package com.example.meta1_4;

public class FirebaseFactory implements NotificacionFactory{
    @Override
    public Notificador crearNotificador(){
        return new FirebaseNotificador();
    }

    @Override
    public Configurador crearConfigurador(){
        return new FirebaseConfigurador();
    }

    @Override
    public Plantilla crearPlantilla(){
        return new FirebasePlantilla();
    }
}
