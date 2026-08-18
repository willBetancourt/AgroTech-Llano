public class Main {

    public static void main(String[] args) {

        
        EstacionMonitoreo estacion = new EstacionMonitoreo();

       
        SensorHumedadSuelo sensorHumedad1 =
                new SensorHumedadSuelo("H-001", "Lote Norte");

        SensorHumedadSuelo sensorHumedad2 =
                new SensorHumedadSuelo("H-002", "Lote Sur");

        SensorTemperatura sensorTemperatura1 =
                new SensorTemperatura("T-001", "Invernadero 1");

        SensorTemperatura sensorTemperatura2 =
                new SensorTemperatura("T-002", "Invernadero 2");

        
        estacion.agregarSensor(sensorHumedad1);
        estacion.agregarSensor(sensorHumedad2);
        estacion.agregarSensor(sensorTemperatura1);
        estacion.agregarSensor(sensorTemperatura2);

        
        estacion.procesarLecturas();

        
        estacion.mostrarSensoresCriticos();
    }
}