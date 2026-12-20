public class Tarea {
    private String titulo;
    private String asignatura;
    private boolean completada;

    public Tarea(String titulo, String asignatura) {
        this.titulo = titulo;
        this.asignatura = asignatura;
        this.completada = false;
    }

    public String getResumen() {
        return "[" + asignatura + "] " + titulo + " - Pendiente";
    }
}
