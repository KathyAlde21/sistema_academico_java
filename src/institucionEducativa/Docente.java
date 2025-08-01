package institucionEducativa;

/*
 * Gestión de Docentes
 * - Registrar docentes con RUT, nombre, área de especialización.
 * - Asociar docentes a uno o más cursos que dictan.
 * 
 */
import java.util.ArrayList;

public class Docente {

	private String rut;
    private String nombre;
    private String areaEspecializacion;
    private ArrayList<Curso> cursos;

    /**
     * Constructor principal de Docente.
     * @param rut RUT único del docente.
     * @param nombre Nombre completo.
     * @param areaEspecializacion Área de especialización.
     */
    public Docente(String rut, String nombre, String areaEspecializacion) {
        this.rut = rut;
        this.nombre = nombre;
        this.areaEspecializacion = areaEspecializacion;
        this.cursos = new ArrayList<>();
    }

    /**
     * Asocia un curso al docente.
     * @param curso Curso dictado.
     */
    public void agregarCurso(Curso curso) {
        if (!cursos.contains(curso)) {
            cursos.add(curso);
        }
    }

    /**
     * Obtiene la carga académica (# de cursos).
     * @return Número de cursos.
     */
    public int obtenerCargaAcademica() {
        return cursos.size();
    }

    
    
    // Getters y Setters
    
	/**
	 * @return the rut
	 */
	public String getRut() {
		return rut;
	}

	/**
	 * @param rut the rut to set
	 */
	public void setRut(String rut) {
		this.rut = rut;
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
	 * @return the areaEspecializacion
	 */
	public String getAreaEspecializacion() {
		return areaEspecializacion;
	}

	/**
	 * @param areaEspecializacion the areaEspecializacion to set
	 */
	public void setAreaEspecializacion(String areaEspecializacion) {
		this.areaEspecializacion = areaEspecializacion;
	}

	/**
	 * @return the cursos
	 */
	public ArrayList<Curso> getCursos() {
		return cursos;
	}

	/**
	 * @param cursos the cursos to set
	 */
	public void setCursos(ArrayList<Curso> cursos) {
		this.cursos = cursos;
	}

    
	
}
