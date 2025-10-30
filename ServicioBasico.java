public class ServicioBasico implements Servicio {
    private String vehiculo;

    public ServicioBasico(String vehiculo) {
        this.vehiculo = vehiculo;
    }

    @Override
    public String realizar() {
        return "Servicio básico para: " + vehiculo;
    }
}
