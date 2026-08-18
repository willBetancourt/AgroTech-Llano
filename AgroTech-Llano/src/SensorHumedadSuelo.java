import java.util.Random;

public class SensorHumedadSuelo extends Sensor {

    private double humedadPct;
    private final Random random = new Random();

    public SensorHumedadSuelo(String id, String ubicacion) {
        super(id, ubicacion);
    }

    @Override
    public double tomarLectura() {

        if (!isActivo()) {
            return -1;
        }

        humedadPct = random.nextDouble() * 100;

        setUltimaLectura(humedadPct);

        return humedadPct;
    }

    @Override
    public String evaluarEstado() {

        if (getUltimaLectura() == null) {
            return "SIN LECTURA";
        }

        if (getUltimaLectura() < 20) {
            return "CRITICO";
        }

        return "NORMAL";
    }

    public double getHumedadPct() {
        return humedadPct;
    }
}