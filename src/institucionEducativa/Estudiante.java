package institucionEducativa;

/*
 * Gestión de Estudiantes
 * - Registrar estudiantes con RUT, nombre, carrera y año de ingreso.
 * - Asociar estudiantes a uno o varios cursos.
 * - Obtener el promedio general del estudiante basado en sus evaluaciones.
 * 
 */
import java.util.ArrayList;

public class Estudiante {
	private String rut;
    private String nombre;
    private String carrera;
    private int anioIngreso;
    private ArrayList<Inscripcion> inscripciones;

    /**
     * Constructor principal de Estudiante.
     * @param rut RUT único del estudiante.
     * @param nombre Nombre completo.
     * @param carrera Carrera que cursa.
     * @param anioIngreso Año de ingreso.
     */
    public Estudiante(String rut, String nombre, String carrera, int anioIngreso) {
        this.rut = rut;
        this.nombre = nombre;
        this.carrera = carrera;
        this.anioIngreso = anioIngreso;
        this.inscripciones = new ArrayList<>();
    }

    /**
     * Agrega una inscripción a la lista del estudiante.
     * @param ins Incursión al curso.
     */
    public void agregarInscripcion(Inscripcion ins) {
        if (!inscripciones.contains(ins)) {
            inscripciones.add(ins);
        }
    }

    /**
     * Calcula el promedio general del estudiante.
     * @return Promedio de notas.
     */
    public double calcularPromedioGeneral() {
        double suma = 0;
        int count = 0;
        for (Inscripcion ins : inscripciones) {
            if (ins.getNotaFinal() >= 0) {
                suma += ins.getNotaFinal();
                count++;
            }
        }
        return count > 0 ? suma / count : 0;
    }

    // Getters y Setters
    public String getRut() { return rut; }
    public void setRut(String rut) { this.rut = rut; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }
    public int getAnioIngreso() { return anioIngreso; }
    public void setAnioIngreso(int anioIngreso) { this.anioIngreso = anioIngreso; }
    public ArrayList<Inscripcion> getInscripciones() { return inscripciones; }

}
