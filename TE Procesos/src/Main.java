public class Main {
    public static void main(String[] args) {
        Concesionario concesionario = new Concesionario();

        // Creamos 9 clientes
        for (int i = 1; i <= 9; i++) {
            int numeroVehiculo = (i % 4) + 1; // Vehículos 1 a 4
            Cliente cliente = new Cliente(concesionario, "Cliente_" + i, numeroVehiculo);
            cliente.start();
        }
    }
}
