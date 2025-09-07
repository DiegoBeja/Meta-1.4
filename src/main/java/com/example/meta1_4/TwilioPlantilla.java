package com.example.meta1_4;

public class TwilioPlantilla implements Plantilla{
    private String estilo;

    @Override
    public String aplicarPlantilla(String mensaje){
        if(estilo.equals("urgente")){
            return "[URGENTE] " + mensaje;
        }
        return "[Twilio] " + mensaje;
    }

    @Override
    public void setEstilo(String estilo){
        this.estilo = estilo;
    }
}
