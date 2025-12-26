class Cliente extends Thread {
    private Concesionario concesionario;
    private String nombreCliente;
    private int numeroVehiculo;

    public Cliente(Concesionario concesionario, String nombreCliente, int numeroVehiculo) {
        this.concesionario = concesionario;
        this.nombreCliente = nombreCliente;
        this.numeroVehiculo = numeroVehiculo;
    }

    @Override
    public void run() {
        concesionario.probarVehiculo(nombreCliente, numeroVehiculo);
    }
}
