import java.util.ArrayList;
import java.util.List;

public class EstacionMonitoreo {

    private List<Sensor> sensores;

    public EstacionMonitoreo() {
        sensores = new ArrayList<>();
    }

    
    public void agregarSensor(Sensor sensor) {
        if (sensor != null) {
            sensores.add(sensor);
        }
    }

   
    public void procesarLecturas() {

        System.out.println("===== LECTURAS DE LOS SENSORES =====");

        for (Sensor sensor : sensores) {

            double lectura = sensor.tomarLectura();

            if (lectura == -1) {
                System.out.println(
                    sensor.getId() + " - SENSOR INACTIVO"
                );
            } else {
                System.out.printf(
                    "%s | Ubicacion: %s | Lectura: %.2f | Estado: %s%n",
                    sensor.getId(),
                    sensor.getUbicacion(),
                    lectura,
                    sensor.evaluarEstado()
                );
            }
        }
    }

    
    public List<Sensor> obtenerSensoresCriticos() {

        List<Sensor> criticos = new ArrayList<>();

        for (Sensor sensor : sensores) {

            if (sensor.getUltimaLectura() == null) {
                continue;
            }

            if (sensor.evaluarEstado().equals("CRITICO")) {
                criticos.add(sensor);
            }
        }

        return criticos;
    }

    
    public void mostrarSensoresCriticos() {

        List<Sensor> criticos = obtenerSensoresCriticos();

        System.out.println("\n===== SENSORES EN ESTADO CRITICO =====");

        if (criticos.isEmpty()) {
            System.out.println("No hay sensores en estado critico.");
            return;
        }

        for (Sensor sensor : criticos) {

            System.out.printf(
                "%s | Ubicacion: %s | Lectura: %.2f | Estado: %s%n",
                sensor.getId(),
                sensor.getUbicacion(),
                sensor.getUltimaLectura(),
                sensor.evaluarEstado()
            );
        }
    }
}