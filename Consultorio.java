public final class Consultorio {
    private final ConfiguracionHospital configuracion;
    public Consultorio(ConfiguracionHospital configuracion) { this.configuracion = configuracion; }
    public int duracionPredeterminada() { return configuracion.getDuracionTurnoMinutos(); }
}
