public abstract class ServicioDecorador implements Servicio {
    protected Servicio servicio; // composición

    public ServicioDecorador(Servicio servicio) {
        this.servicio = servicio;
    }

    @Override
    public String realizar() {
        return servicio.realizar();
    }
}
