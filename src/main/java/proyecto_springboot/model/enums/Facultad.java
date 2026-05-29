package proyecto_springboot.model.enums;

public enum Facultad {
    INGENIERIA("Facultad de Ingeniería"),
    CIENCIAS_ADMINISTRATIVAS_Y_ECONOMICAS("Facultad de Ciencias Administrativas y Económicas"),
    DERECHO_Y_CIENCIAS_FORENSES("Facultad de Derecho y Ciencias Forenses"),
    EDUCACION_Y_CIENCIAS_SOCIALES("Facultad de Educación y Ciencias Sociales"),
    CIENCIAS_BASICAS_Y_AREAS_COMUNES("Departamento de Ciencias Básicas y Áreas Comunes");

    private final String nombre;

    Facultad(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

}
