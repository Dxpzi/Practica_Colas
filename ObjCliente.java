public class ObjCliente {

    private int id;
    private String nombre;
    private String tipoServicio;
    private String horaLlegada;
    private boolean atendido;

    public ObjCliente() {
    }

    public ObjCliente(int id, String nombre, String tipoServicio, String horaLlegada, boolean atendido) {
        this.id = id;
        this.nombre = nombre;
        this.tipoServicio = tipoServicio;
        this.horaLlegada = horaLlegada;
        this.atendido = atendido;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public String getHoraLlegada() {
        return horaLlegada;
    }

    public void setHoraLlegada(String horaLlegada) {
        this.horaLlegada = horaLlegada;
    }

    public boolean isAtendido() {
        return atendido;
    }

    public void setAtendido(boolean atendido) {
        this.atendido = atendido;
    }

    @Override
    public String toString() {

        String estado;

        if (atendido) {
            estado = "Atendido";
        } else {
            estado = "En espera";
        }
        return "-----------------------------\n" +
                "Turno: " + id + "\n" +
                "Nombre: " + nombre + "\n" +
                "Servicio: " + tipoServicio + "\n" +
                "Hora: " + horaLlegada + "\n" +
                "Estado: " + estado + "\n" +
                "-----------------------------";
    }

}
