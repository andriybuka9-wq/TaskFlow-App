package taskflow;

import java.io.Serializable;

public class Tarea implements Serializable {

    private String descripcion;
    private boolean completada;

    public Tarea(String descripcion) {
        this.descripcion = descripcion;
        this.completada = false;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void completar() {
        completada = true;
    }

    @Override
    public String toString() {
        return descripcion + ";" + completada;
    }

    public static Tarea fromString(String linea) {
        String[] partes = linea.split(";");
        Tarea t = new Tarea(partes[0]);
        if (partes.length > 1 && Boolean.parseBoolean(partes[1])) {
            t.completar();
        }
        return t;
    }
}