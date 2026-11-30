import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("Instancias antes del primer acceso: " + ConfiguracionHospital.instanciasCreadas());
        ConfiguracionHospital configuracion = ConfiguracionHospital.getInstancia();
        RecepcionHospital recepcion = new RecepcionHospital(configuracion);
        Consultorio consultorio = new Consultorio(ConfiguracionHospital.getInstancia());
        configuracion.configurar("Hospital del Valle", LocalTime.of(7, 30), LocalTime.of(19, 30), 25);
        System.out.println("Recepción: " + recepcion.horario());
        System.out.println("Consultorio: turnos de " + consultorio.duracionPredeterminada() + " minutos");
        ConfiguracionHospital.getInstancia();
        System.out.println("Instancias tras varios accesos: " + ConfiguracionHospital.instanciasCreadas());
    }
}
