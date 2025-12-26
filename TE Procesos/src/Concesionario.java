import java.util.concurrent.Semaphore;

class Concesionario {
    // Semáforo que permite máximo 4 clientes simultáneamente
    private Semaphore semaforoVehiculos = new Semaphore(4, true);

    public void probarVehiculo(String nombreCliente, int numeroVehiculo) {
        try {
            // Esperar a que haya un vehículo disponible
            semaforoVehiculos.acquire();

            // Mensaje de inicio de prueba
            System.out.println(nombreCliente + " ... probando vehículo ... " + numeroVehiculo);

            // Simular tiempo de prueba del vehículo (aleatorio entre 1 y 5 segundos)
            Thread.sleep((long) (Math.random() * 5000) + 1000);

            // Mensaje al terminar de probar
            System.out.println(nombreCliente + " ... terminó de probar el vehículo ... " + numeroVehiculo);

            // Liberar el vehículo
            semaforoVehiculos.release();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}





