public class Lavado extends ServicioDecorador {

    public Lavado(Servicio servicio) {
        super(servicio);
    }

    @Override
    public String realizar() {
        return super.realizar() + " | Lavado realizado";
    }
}
