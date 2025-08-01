package institucionEducativa;

/*
 * Gestión de Cursos
 * - Crear cursos con código, nombre, número de créditos, y docente asignado.
 * - Gestionar la inscripción de estudiantes a cursos.
 * - Asociar evaluaciones a los cursos (exámenes, tareas, controles).
 * 
 */
import java.util.ArrayList;

public class Curso {

	private String codigo;
    private String nombre;
    private int creditos;
    private Docente docente;
    private ArrayList<Evaluacion> evaluaciones;

    /**
     * Constructor principal de Curso.
     * @param codigo Código único del curso.
     * @param nombre Nombre del curso.
     * @param creditos Número de créditos.
     * @param docente Docente asignado.
     */
    public Curso(String codigo, String nombre, int creditos, Docente docente) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.docente = docente;
        this.evaluaciones = new ArrayList<>();
        docente.agregarCurso(this);
    }

    /**
     * Agrega una evaluación al curso.
     * @param ev Evaluación a asociar.
     */
    public void agregarEvaluacion(Evaluacion ev) {
        if (!evaluaciones.contains(ev)) {
            evaluaciones.add(ev);
        }
    }

    /**
     * Calcula el promedio del curso basado en todas las inscripciones.
     * @return Promedio del curso.
     */
    public double calcularPromedioCurso() {
        double suma = 0;
        int count = 0;
        for (Evaluacion ev : evaluaciones) {
            suma += ev.calcularPromedio();
            count++;
        }
        return count > 0 ? suma / count : 0;
    }

    
    // Getters y Setters
	/**
	 * @return the codigo
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * @param codigo the codigo to set
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * @return the nombre
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * @param nombre the nombre to set
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * @return the creditos
	 */
	public int getCreditos() {
		return creditos;
	}

	/**
	 * @param creditos the creditos to set
	 */
	public void setCreditos(int creditos) {
		this.creditos = creditos;
	}

	/**
	 * @return the docente
	 */
	public Docente getDocente() {
		return docente;
	}

	/**
	 * @param docente the docente to set
	 */
	public void setDocente(Docente docente) {
		this.docente = docente;
	}

	/**
	 * @return the evaluaciones
	 */
	public ArrayList<Evaluacion> getEvaluaciones() {
		return evaluaciones;
	}

	/**
	 * @param evaluaciones the evaluaciones to set
	 */
	public void setEvaluaciones(ArrayList<Evaluacion> evaluaciones) {
		this.evaluaciones = evaluaciones;
	}

	
}
