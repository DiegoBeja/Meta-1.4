package com.example.meta1_4;

public class MailChimpPlantilla implements Plantilla{
    private String estilo;

    @Override
    public String aplicarPlantilla(String mensaje){
        if(estilo.equals("urgente")){
            return "[URGENTE] " + mensaje;
        }
        return "[MailChimp] " + mensaje;
    }

    @Override
    public void setEstilo(String estilo){
        this.estilo = estilo;
    }
}
