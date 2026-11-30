public final class RecepcionHospital {
    private final ConfiguracionHospital configuracion;
    public RecepcionHospital(ConfiguracionHospital configuracion) { this.configuracion = configuracion; }
    public String horario() {
        return configuracion.getNombre() + ": " + configuracion.getApertura() + " a " + configuracion.getCierre();
    }
}
