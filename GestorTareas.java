import java.util.ArrayList;

public class GestorTareas {
    private ArrayList<Tarea> listaTareas = new ArrayList<>();

    public void agregarTarea(String titulo, String asignatura) {
        listaTareas.add(new Tarea(titulo, asignatura));
    }

    public void listarPendientes() {
        for (Tarea t : listaTareas) {
            System.out.println(t.getResumen());
        }
    }

    public static void main(String[] args) {
        GestorTareas gestor = new GestorTareas();
        gestor.agregarTarea("Practica Control de Versiones Git", "Introduccion a las TIC");
        gestor.agregarTarea("Implementacion de Grafos", "Estructura de Datos");
        gestor.listarPendientes();
    }
}
