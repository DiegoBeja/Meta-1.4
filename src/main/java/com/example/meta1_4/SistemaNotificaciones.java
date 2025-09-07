package com.example.meta1_4;

// Cliente principal
public class SistemaNotificaciones {
    private NotificacionFactory factory;
    private Notificador notificador;
    private Configurador configurador;
    private Plantilla plantilla;

    public SistemaNotificaciones(NotificacionFactory factory) {
        this.factory = factory;
    }

    public void inicializar() {
        this.notificador = factory.crearNotificador();
        this.configurador = factory.crearConfigurador();
        this.plantilla = factory.crearPlantilla();
    }

    public void configurarSistema(String[] parametros) {
        configurador.configurar(parametros);
        System.out.println("Configuración: " + configurador.obtenerConfiguracion());
    }

    public void enviarNotificacion(String destinatario, String mensaje) {
        if (notificador.verificarConexion()) {
            String mensajeFormateado = plantilla.aplicarPlantilla(mensaje);
            notificador.enviar(destinatario, mensajeFormateado);
        } else {
            System.out.println("Error: No hay conexión con el proveedor, cambiando proveedor");
            cambiarProveedor(destinatario, mensaje);
        }
    }

    public void probarPlantilla(String mensaje) {
        plantilla.setEstilo("urgente");
        String resultado = plantilla.aplicarPlantilla(mensaje);
        System.out.println("Plantilla aplicada: " + resultado);
    }

    public void cambiarProveedor(String destinatario, String mensaje){
        NotificacionFactory alternativa = alternativasProveedor(factory);

        if(alternativa != null){
            this.factory = alternativa;
            inicializar();
            plantilla.setEstilo("urgente");
            String mensajeNuevo = plantilla.aplicarPlantilla(mensaje);
            notificador.enviar(destinatario, mensajeNuevo);
        }
    }

    public NotificacionFactory alternativasProveedor(NotificacionFactory actual){
        if(actual instanceof SendGridFactory){
            return new MailChimpFactory();
        } else if(actual instanceof TwilioFactory){
            return new NexmoFactory();
        } else if(actual instanceof FirebaseFactory){
            return new OneSignalFactory();
        }
        return null;
    }
}
