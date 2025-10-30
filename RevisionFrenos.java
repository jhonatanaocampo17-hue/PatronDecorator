public class RevisionFrenos extends ServicioDecorador {

    public RevisionFrenos(Servicio servicio) {
        super(servicio);
    }

    @Override
    public String realizar() {
        return super.realizar() + " | Revisión de frenos completada";
    }
}
