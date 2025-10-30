public class Ejecutar {
    public static void main(String[] args) {

        // Vehículo 1: solo servicio básico
        Servicio vehiculo1 = new ServicioBasico("Chevrolet Spark");
        System.out.println(vehiculo1.realizar());

        // Vehículo 2: servicio básico + lavado
        Servicio vehiculo2 = new Lavado(new ServicioBasico("Mazda 3"));
        System.out.println(vehiculo2.realizar());

        // Vehículo 3: servicio básico + cambio de aceite + lavado
        Servicio vehiculo3 = new Lavado(new CambioAceite(new ServicioBasico("Toyota Corolla")));
        System.out.println(vehiculo3.realizar());

        // Vehículo 4: servicio básico + cambio de aceite + revisión de frenos + lavado
        Servicio vehiculo4 = new Lavado(
                new RevisionFrenos(
                        new CambioAceite(
                                new ServicioBasico("Renault Logan"))));
        System.out.println(vehiculo4.realizar());
    }
}
