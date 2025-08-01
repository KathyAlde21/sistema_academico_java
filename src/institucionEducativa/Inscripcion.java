package institucionEducativa;

/*
 * Reportes y Consultas
 * - Listar todos los estudiantes inscritos en un curso.
 * - Mostrar las calificaciones de un estudiante en todos sus cursos.
 * - Reportar los cursos con promedios más altos.
 * - Mostrar docentes con mayor carga académica (número de cursos).
 */

public class Inscripcion {

	private Estudiante estudiante;
    private Curso curso;
    private double notaFinal;

    /**
     * Constructor de Inscripción.
     * @param estudiante Estudiante inscrito.
     * @param curso Curso al que se inscribe.
     */
    public Inscripcion(Estudiante estudiante, Curso curso) {
        this.estudiante = estudiante;
        this.curso = curso;
        this.notaFinal = -1; // Sin calificar aún
        estudiante.agregarInscripcion(this);
    }

    /**
     * Asigna la nota final de la inscripción.
     * @param nota Nota final.
     */
    public void asignarNotaFinal(double nota) {
        if (nota >= 0 && nota <= 100) {
            this.notaFinal = nota;
        }
    }

    
    // Getters y Setters
	/**
	 * @return the estudiante
	 */
	public Estudiante getEstudiante() {
		return estudiante;
	}

	/**
	 * @param estudiante the estudiante to set
	 */
	public void setEstudiante(Estudiante estudiante) {
		this.estudiante = estudiante;
	}

	/**
	 * @return the curso
	 */
	public Curso getCurso() {
		return curso;
	}

	/**
	 * @param curso the curso to set
	 */
	public void setCurso(Curso curso) {
		this.curso = curso;
	}

	/**
	 * @return the notaFinal
	 */
	public double getNotaFinal() {
		return notaFinal;
	}

	/**
	 * @param notaFinal the notaFinal to set
	 */
	public void setNotaFinal(double notaFinal) {
		this.notaFinal = notaFinal;
	}
	
	
}
