public class CambioAceite extends ServicioDecorador {

    public CambioAceite(Servicio servicio) {
        super(servicio);
    }

    @Override
    public String realizar() {
        return super.realizar() + " | Cambio de aceite realizado";
    }
}
