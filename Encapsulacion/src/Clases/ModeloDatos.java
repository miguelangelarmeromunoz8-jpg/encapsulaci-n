package Clases;

import java.util.HashMap;
import Entidades.Estudiante;

public class ModeloDatos {

    private HashMap<String, Estudiante> estudiantes;

    public ModeloDatos() {
        estudiantes = new HashMap<>();
    }

    public String registrarEstudiante(Estudiante est) {

        if(!estudiantes.containsKey(est.getNombre())) {
            estudiantes.put(est.getNombre(), est);
            return "ok";
        }

        return "Estudiante ya existe";
    }

    public HashMap<String, Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public Estudiante consultar(String nombre) {
        return estudiantes.get(nombre);
    }
}