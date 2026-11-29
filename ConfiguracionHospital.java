import java.time.LocalTime;
import java.util.concurrent.atomic.AtomicInteger;

public final class ConfiguracionHospital {
    private static final AtomicInteger INSTANCIAS_CREADAS = new AtomicInteger();
    private String nombre = "Hospital Municipal del Sur";
    private LocalTime apertura = LocalTime.of(8, 0);
    private LocalTime cierre = LocalTime.of(20, 0);
    private int duracionTurnoMinutos = 20;

    private ConfiguracionHospital() { INSTANCIAS_CREADAS.incrementAndGet(); }
    private static class Holder { private static final ConfiguracionHospital INSTANCIA = new ConfiguracionHospital(); }
    public static ConfiguracionHospital getInstancia() { return Holder.INSTANCIA; }
    public static int instanciasCreadas() { return INSTANCIAS_CREADAS.get(); }

    public synchronized String getNombre() { return nombre; }
    public synchronized LocalTime getApertura() { return apertura; }
    public synchronized LocalTime getCierre() { return cierre; }
    public synchronized int getDuracionTurnoMinutos() { return duracionTurnoMinutos; }
    public synchronized void configurar(String nombre, LocalTime apertura, LocalTime cierre, int duracionMinutos) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre obligatorio");
        if (apertura == null || cierre == null || !cierre.isAfter(apertura))
            throw new IllegalArgumentException("El cierre debe ser posterior a la apertura");
        if (duracionMinutos <= 0) throw new IllegalArgumentException("La duración debe ser positiva");
        this.nombre = nombre.trim();
        this.apertura = apertura;
        this.cierre = cierre;
        this.duracionTurnoMinutos = duracionMinutos;
    }
}
