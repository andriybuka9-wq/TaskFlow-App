package taskflow;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static final String ARCHIVO = "tareas.txt";

    public static void main(String[] args) {

        ArrayList<Tarea> tareas = cargarTareas();
        Scanner sc = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\n===== TASKFLOW =====");
            System.out.println("1 - Agregar tarea");
            System.out.println("2 - Ver tareas");
            System.out.println("3 - Completar tarea");
            System.out.println("4 - Eliminar tarea");
            System.out.println("5 - Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            if (opcion == 1) {

                System.out.print("Escribe la tarea: ");
                String desc = sc.nextLine();

                tareas.add(new Tarea(desc));
                guardarTareas(tareas);
                System.out.println("✔ Tarea agregada");

            } else if (opcion == 2) {

                mostrarTareas(tareas);

            } else if (opcion == 3) {

                if (!tareas.isEmpty()) {

                    mostrarTareas(tareas);

                    int index = sc.nextInt();
                    sc.nextLine();

                    if (index >= 0 && index < tareas.size()) {
                        tareas.get(index).completar();
                        guardarTareas(tareas);
                        System.out.println("✔ Tarea completada");
                    }

                } else {
                    System.out.println("No hay tareas.");
                }

            } else if (opcion == 4) {

                if (!tareas.isEmpty()) {

                    mostrarTareas(tareas);

                    int index = sc.nextInt();
                    sc.nextLine();

                    if (index >= 0 && index < tareas.size()) {
                        tareas.remove(index);
                        guardarTareas(tareas);
                        System.out.println("✔ Tarea eliminada");
                    }

                } else {
                    System.out.println("No hay tareas.");
                }

            } else if (opcion == 5) {
                guardarTareas(tareas);
                System.out.println("Saliendo...");
            }

        } while (opcion != 5);

        sc.close();
    }

    // Mostrar tareas
    static void mostrarTareas(ArrayList<Tarea> tareas) {
        System.out.println("\nLista de tareas:");

        if (tareas.isEmpty()) {
            System.out.println("No hay tareas.");
        } else {
            for (int i = 0; i < tareas.size(); i++) {
                System.out.println(i + " - " + tareas.get(i).getDescripcion()
                        + " | completada: " + tareas.get(i).isCompletada());
            }
        }
    }

    // Guardar tareas
    static void guardarTareas(ArrayList<Tarea> tareas) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARCHIVO))) {

            for (Tarea t : tareas) {
                writer.write(t.toString());
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error guardando tareas");
        }
    }

    // Cargar tareas
    static ArrayList<Tarea> cargarTareas() {

        ArrayList<Tarea> tareas = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(ARCHIVO))) {

            String linea;

            while ((linea = reader.readLine()) != null) {
                tareas.add(Tarea.fromString(linea));
            }

        } catch (IOException e) {
            // si no existe archivo no pasa nada
        }

        return tareas;
    }
}