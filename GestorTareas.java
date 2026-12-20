import java.util.ArrayList;

public class GestorTareas {
    private ArrayList<Tarea> listaTareas = new ArrayList<>();

    public void agregarTarea(String titulo, String asignatura) {
        listaTareas.add(new Tarea(titulo, asignatura));
    }
}
