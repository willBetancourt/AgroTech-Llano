import java.util.Random;

public class SensorTemperatura extends Sensor {

    private double celsius;
    private final Random random = new Random();

    public SensorTemperatura(String id, String ubicacion) {
        super(id, ubicacion);
    }

    @Override
    public double tomarLectura() {

        if (!isActivo()) {
            return -1;
        }

        
        celsius = 15 + random.nextDouble() * 30;

        setUltimaLectura(celsius);

        return celsius;
    }

    @Override
    public String evaluarEstado() {

        if (getUltimaLectura() == null) {
            return "SIN LECTURA";
        }

        if (getUltimaLectura() > 38) {
            return "CRITICO";
        }

        return "NORMAL";
    }

    public double getCelsius() {
        return celsius;
    }
}