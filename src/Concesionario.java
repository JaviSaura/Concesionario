import java.util.concurrent.Semaphore;

public class Concesionario {

    private static final int NUM_VEHICULOS  = 4;  //Número de vehículos disponibles
    private static final int NUM_CLIENTES = 9;  //Número de clientes que quieren probarlos

    public static void main (String[] args){

        // Semafóro con 4 permisos para controlar acceso a vehiculos
        Semaphore semaforo = new Semaphore(NUM_VEHICULOS);

        // Crear y lanzar hilos de clientes
        for (int i = 1; i <= NUM_CLIENTES; i++) {
            String nombreCliente = "Cliente_" + i;

            Thread cliente = new Thread (() -> {
                try {
                    // Solicita permiso para acceder al vehículo
                    semaforo.acquire();
                    // Determinar que vehículo está usando
                    int vehiculo = NUM_VEHICULOS - semaforo.availablePermits();
                    // Mensaje al iniciar la prueba
                    System.out.println(nombreCliente + "... probando vehículo ..." + vehiculo);
                    //Simular el tiempo de prueba con sleep aleatorio (1-3 segundos)
                    Thread.sleep((long)(Math.random() * 3000) + 1000);
                    // Mensaje al terminar la prueba
                    System.out.println(nombreCliente + "... terminó de probar el vehiculo ..." + vehiculo);
                    // Liberar el vehiculo (permiso del semáforo)
                    semaforo.release();

                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });

            cliente.start(); // Lanzar hilo
        }
    }


}
