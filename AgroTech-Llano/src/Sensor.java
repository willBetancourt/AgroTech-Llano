public abstract class Sensor {

   
    private String id;
    private String ubicacion;
    private boolean activo;
    private Double ultimaLectura;

    
    public Sensor(String id, String ubicacion) {
        this.id = id;
        this.ubicacion = ubicacion;
        this.activo = true;
        this.ultimaLectura = null;
    }

    
    public String getId() {
        return id;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Double getUltimaLectura() {
        return ultimaLectura;
    }

    
    protected void setUltimaLectura(double lectura) {
        this.ultimaLectura = lectura;
    }

    
    public abstract double tomarLectura();

   
    public abstract String evaluarEstado();
}