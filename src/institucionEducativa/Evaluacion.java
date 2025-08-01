package institucionEducativa;

/*
 * Evaluaciones
 * - Crear evaluaciones asociadas a cursos con tipo (Examen, Trabajo, Control), fecha y puntaje máximo.
 * - Asignar calificaciones individuales por estudiante para cada evaluación.
 * - Calcular automáticamente el promedio del curso y de cada estudiante.
 */
import java.time.LocalDate;
import java.util.HashMap;

public class Evaluacion {

	public enum Tipo { EXAMEN, TRABAJO, CONTROL }

    private Tipo tipo;
    private LocalDate fecha;
    private double puntajeMaximo;
    private Curso curso;
    private HashMap<Estudiante, Double> notas;

    /**
     * Constructor de Evaluación.
     * @param tipo Tipo de evaluación.
     * @param fecha Fecha de realización.
     * @param puntajeMaximo Puntaje máximo.
     * @param curso Curso asociado.
     */
    public Evaluacion(Tipo tipo, LocalDate fecha, double puntajeMaximo, Curso curso) {
        this.tipo = tipo;
        this.fecha = fecha;
        this.puntajeMaximo = puntajeMaximo;
        this.curso = curso;
        this.notas = new HashMap<>();
        curso.agregarEvaluacion(this);
    }

    /**
     * Asigna una nota a un estudiante.
     * @param est Estudiante a calificar.
     * @param nota Nota obtenida.
     */
    public void asignarNota(Estudiante est, double nota) {
        if (nota >= 0 && nota <= puntajeMaximo) {
            notas.put(est, nota);
        }
    }

    /**
     * Calcula el promedio de esta evaluación.
     * @return Promedio de notas.
     */
    public double calcularPromedio() {
        double suma = 0;
        for (Double n : notas.values()) {
            suma += n;
        }
        return notas.size() > 0 ? suma / notas.size() : 0;
    }

    
    // Getters y Setters
	/**
	 * @return the tipo
	 */
	public Tipo getTipo() {
		return tipo;
	}

	/**
	 * @param tipo the tipo to set
	 */
	public void setTipo(Tipo tipo) {
		this.tipo = tipo;
	}

	/**
	 * @return the fecha
	 */
	public LocalDate getFecha() {
		return fecha;
	}

	/**
	 * @param fecha the fecha to set
	 */
	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	/**
	 * @return the puntajeMaximo
	 */
	public double getPuntajeMaximo() {
		return puntajeMaximo;
	}

	/**
	 * @param puntajeMaximo the puntajeMaximo to set
	 */
	public void setPuntajeMaximo(double puntajeMaximo) {
		this.puntajeMaximo = puntajeMaximo;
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
	 * @return the notas
	 */
	public HashMap<Estudiante, Double> getNotas() {
		return notas;
	}

	/**
	 * @param notas the notas to set
	 */
	public void setNotas(HashMap<Estudiante, Double> notas) {
		this.notas = notas;
	}

	
}
