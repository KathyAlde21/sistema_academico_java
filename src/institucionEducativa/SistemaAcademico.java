package institucionEducativa;

import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Comparator;

public class SistemaAcademico {

	//Main para ejecutar está en la última línea
	
	private ArrayList<Estudiante> estudiantes;
    private ArrayList<Docente> docentes;
    private ArrayList<Curso> cursos;
    private Scanner scanner;
    
    /**
     * Constructor que inicializa las colecciones y el scanner.
     */
    public SistemaAcademico() {
        estudiantes = new ArrayList<>();
        docentes = new ArrayList<>();
        cursos = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    /**
     * Inicia el menú principal.
     */
    public void iniciar() {
        int opcion = -1;
        while (opcion != 0) {
            mostrarMenu();
            opcion = Integer.parseInt(scanner.nextLine());
            switch (opcion) {
                case 1: registrarEstudiante(); break;
                case 2: registrarDocente(); break;
                case 3: crearCurso(); break;
                case 4: gestionarInscripcion(); break;
                case 5: gestionarEvaluacion(); break;
                case 6: generarReportes(); break;
                case 0: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción inválida");
            }
        }
    }
    
    /**
     * Muestra el menú principal en consola.
     */
    private void mostrarMenu() {
        System.out.println("--- Sistema Académico ---");
        System.out.println("1. Registrar Estudiante");
        System.out.println("2. Registrar Docente");
        System.out.println("3. Crear Curso");
        System.out.println("4. Inscribir Estudiante a Curso");
        System.out.println("5. Asignar Evaluación");
        System.out.println("6. Reportes");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }
    
    /* --------------------------------------------------------------------------- */
    /**
     * Registra un nuevo estudiante en el sistema.
     */
    private void registrarEstudiante() {
        System.out.print("RUT: ");
        String rut = scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Carrera: ");
        String carrera = scanner.nextLine();
        System.out.print("Año de ingreso: ");
        int anio = Integer.parseInt(scanner.nextLine());
        Estudiante est = new Estudiante(rut, nombre, carrera, anio);
        estudiantes.add(est);
        System.out.println("Estudiante registrado exitosamente.");
    }
       
    /* --------------------------------------------------------------------------- */
    /**
     * Registra un nuevo docente en el sistema.
     */
    private void registrarDocente() {
        System.out.print("RUT: ");
        String rut = scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Área de especialización: ");
        String area = scanner.nextLine();
        Docente doc = new Docente(rut, nombre, area);
        docentes.add(doc);
        System.out.println("Docente registrado exitosamente.");
    }
    
    /* --------------------------------------------------------------------------- */
    /**
     * Crea un nuevo curso y lo asocia a un docente.
     */
    private void crearCurso() {
        System.out.print("Código: ");
        String codigo = scanner.nextLine();
        System.out.print("Nombre del curso: ");
        String nombre = scanner.nextLine();
        System.out.print("Créditos: ");
        int creditos = Integer.parseInt(scanner.nextLine());
        System.out.print("RUT del docente asignado: ");
        String rut = scanner.nextLine();
        Docente doc = buscarDocentePorRut(rut);
        if (doc == null) {
            System.out.println("Docente no encontrado.");
            return;
        }
        Curso curso = new Curso(codigo, nombre, creditos, doc);
        cursos.add(curso);
        System.out.println("Curso creado exitosamente.");
    }
    
    /* --------------------------------------------------------------------------- */
    /**
     * Gestiona la creación de evaluaciones y la asignación de notas.
     */
    private void gestionarEvaluacion() {
        System.out.println("1. Crear Evaluación");
        System.out.println("2. Asignar nota a estudiante");
        System.out.print("Opción: ");
        int op = Integer.parseInt(scanner.nextLine());
        switch (op) {
            case 1:
                System.out.print("Código del curso: ");
                String codC = scanner.nextLine();
                Curso cur = buscarCursoPorCodigo(codC);
                if (cur == null) {
                    System.out.println("Curso no encontrado.");
                    break;
                }
                System.out.print("Tipo (EXAMEN/TRABAJO/CONTROL): ");
                String tipoStr = scanner.nextLine();
                Evaluacion.Tipo tipo;
                try {
                    tipo = Evaluacion.Tipo.valueOf(tipoStr.toUpperCase());
                } catch (IllegalArgumentException e) {
                    System.out.println("Tipo inválido.");
                    break;
                }
                System.out.print("Fecha (YYYY-MM-DD): ");
                LocalDate fecha;
                try {
                    fecha = LocalDate.parse(scanner.nextLine());
                } catch (DateTimeParseException e) {
                    System.out.println("Fecha inválida.");
                    break;
                }
                System.out.print("Puntaje máximo: ");
                double max = Double.parseDouble(scanner.nextLine());
                new Evaluacion(tipo, fecha, max, cur);
                System.out.println("Evaluación creada exitosamente.");
                break;
            case 2:
                System.out.print("Código del curso: ");
                String cod2 = scanner.nextLine();
                Curso cur2 = buscarCursoPorCodigo(cod2);
                if (cur2 == null) {
                    System.out.println("Curso no encontrado.");
                    break;
                }
                if (cur2.getEvaluaciones().isEmpty()) {
                    System.out.println("No hay evaluaciones para este curso.");
                    break;
                }
                System.out.println("Evaluaciones disponibles:");
                for (int i = 0; i < cur2.getEvaluaciones().size(); i++) {
                    Evaluacion ev = cur2.getEvaluaciones().get(i);
                    System.out.printf("%d. %s %s%n", i + 1, ev.getTipo(), ev.getFecha());
                }
                System.out.print("Seleccione evaluación: ");
                int idx = Integer.parseInt(scanner.nextLine()) - 1;
                if (idx < 0 || idx >= cur2.getEvaluaciones().size()) {
                    System.out.println("Selección inválida.");
                    break;
                }
                Evaluacion sel = cur2.getEvaluaciones().get(idx);
                System.out.print("RUT del estudiante: ");
                String rutE = scanner.nextLine();
                Estudiante estE = buscarEstudiantePorRut(rutE);
                if (estE == null) {
                    System.out.println("Estudiante no encontrado.");
                    break;
                }
                System.out.print("Nota obtenida: ");
                double nota = Double.parseDouble(scanner.nextLine());
                sel.asignarNota(estE, nota);
                System.out.println("Nota asignada exitosamente.");
                break;
            default:
                System.out.println("Opción inválida.");
        }
    }

    /* --------------------------------------------------------------------------- */
    /**
     * Genera reportes y consultas sobre el sistema.
     */
    private void generarReportes() {
        System.out.println("1. Listar estudiantes por curso");
        System.out.println("2. Mostrar calificaciones de estudiante");
        System.out.println("3. Reportar cursos por promedio");
        System.out.println("4. Mostrar docentes por carga académica");
        System.out.print("Opción: ");
        int op = Integer.parseInt(scanner.nextLine());
        switch (op) {
            case 1:
                System.out.print("Código del curso: ");
                String codR = scanner.nextLine();
                Curso cR = buscarCursoPorCodigo(codR);
                if (cR == null) {
                    System.out.println("Curso no encontrado.");
                    break;
                }
                System.out.println("Estudiantes inscritos en " + cR.getNombre() + ":");
                for (Estudiante e : estudiantes) {
                    boolean insc = e.getInscripciones().stream()
                        .anyMatch(ins -> ins.getCurso().equals(cR));
                    if (insc) {
                        System.out.printf("- %s (%s)%n", e.getNombre(), e.getRut());
                    }
                }
                break;
            case 2:
                System.out.print("RUT del estudiante: ");
                String rutR = scanner.nextLine();
                Estudiante eR = buscarEstudiantePorRut(rutR);
                if (eR == null) {
                    System.out.println("Estudiante no encontrado.");
                    break;
                }
                System.out.println("Calificaciones finales de " + eR.getNombre() + ":");
                for (Inscripcion ins : eR.getInscripciones()) {
                    System.out.printf("- %s: %.2f%n", ins.getCurso().getCodigo(), ins.getNotaFinal());
                }
                break;
            case 3:
                System.out.println("Cursos ordenados por promedio descendente:");
                cursos.stream()
                    .sorted(Comparator.comparingDouble(Curso::calcularPromedioCurso).reversed())
                    .forEach(c -> System.out.printf("- %s (%.2f)%n", c.getCodigo(), c.calcularPromedioCurso()));
                break;
            case 4:
                System.out.println("Docentes ordenados por carga académica descendente:");
                docentes.stream()
                    .sorted(Comparator.comparingInt(Docente::obtenerCargaAcademica).reversed())
                    .forEach(d -> System.out.printf("- %s: %d cursos%n", d.getNombre(), d.obtenerCargaAcademica()));
                break;
            default:
                System.out.println("Opción inválida.");
        }
    }

    /* --------------------------------------------------------------------------- */
    /**
     * Busca un estudiante por RUT.
     * @param rut RUT del estudiante.
     * @return Estudiante encontrado o null.
     */
    private Estudiante buscarEstudiantePorRut(String rut) {
        return estudiantes.stream()
            .filter(e -> e.getRut().equalsIgnoreCase(rut))
            .findFirst()
            .orElse(null);
    }
    
    /* --------------------------------------------------------------------------- */
    /**
     * Busca un docente por su RUT.
     */
    private Docente buscarDocentePorRut(String rut) {
        return docentes.stream()
            .filter(d -> d.getRut().equalsIgnoreCase(rut))
            .findFirst()
            .orElse(null);
    }
    
    /* --------------------------------------------------------------------------- */
    /**
     * Busca un curso por código.
     * @param codigo Código del curso.
     * @return Curso encontrado o null.
     */
    private Curso buscarCursoPorCodigo(String codigo) {
        return cursos.stream()
            .filter(c -> c.getCodigo().equalsIgnoreCase(codigo))
            .findFirst()
            .orElse(null);
    }
    
    /* --------------------------------------------------------------------------- */
    /**
     * Gestión de inscripciones de estudiantes a cursos.
     */
    private void gestionarInscripcion() {
        System.out.print("Ingrese RUT del estudiante: ");
        String rut = scanner.nextLine();
        Estudiante est = buscarEstudiantePorRut(rut);
        if (est == null) {
            System.out.println("Estudiante no encontrado.");
            return;
        }
        System.out.print("Ingrese código del curso: ");
        String codigo = scanner.nextLine();
        Curso curso = buscarCursoPorCodigo(codigo);
        if (curso == null) {
            System.out.println("Curso no encontrado.");
            return;
        }
        boolean yaInscrito = est.getInscripciones()
            .stream()
            .anyMatch(ins -> ins.getCurso().equals(curso));
        if (yaInscrito) {
            System.out.println("El estudiante ya está inscrito en este curso.");
            return;
        }
        new Inscripcion(est, curso);
        System.out.println("Inscripción realizada correctamente.");
    }
    
    /* --------------------------------------------------------------------------- */
    /**
     * Método main para iniciar la aplicación.
     */ 
    public static void main(String[] args) {
        SistemaAcademico sistema = new SistemaAcademico();
        sistema.iniciar();
    }
}
