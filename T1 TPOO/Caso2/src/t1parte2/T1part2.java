package t1parte2;

public class T1part2 {

    public static void main(String[] args) {

        Curso poo = new Curso("SIST1202A", "Programación Orientada a Objetos", 4);

        try {
            Estudiante e1 = new EstudianteRegular("2025001", "Ana Torres", 800.0, poo);
            Estudiante e2 = new EstudianteBecado("2025002", "Luis Ramírez", 800.0, poo, 0.5);

            Estudiante[] estudiantes = { e1, e2 };

            for (Estudiante est : estudiantes) {
                System.out.println("------------------------------");
                est.mostrarDatos();
                System.out.println("Mensualidad: " + est.calcularMensualidad());
                est.evaluar();
            }

        } catch (IllegalArgumentException ex) {
            System.out.println("Error en los datos: " + ex.getMessage());
        }
    }
}

interface Evaluable {
    void evaluar();
}

abstract class Estudiante implements Evaluable {

    private String codigo;
    private String nombre;
    private double pensionBase;
    private Curso curso;

    public Estudiante(String codigo, String nombre, double pensionBase, Curso curso) {
        if (codigo == null || codigo.isEmpty()) {
            throw new IllegalArgumentException("Código vacío");
        }
        if (nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("Nombre vacío");
        }
        if (pensionBase <= 0) {
            throw new IllegalArgumentException("Pensión base inválida");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.pensionBase = pensionBase;
        this.curso = curso;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPensionBase() {
        return pensionBase;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public abstract double calcularMensualidad();

    public void mostrarDatos() {
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Curso: " + (curso != null ? curso.getNombre() : "Sin curso"));
        System.out.println("Pensión base: " + pensionBase);
    }

    @Override
    public void evaluar() {
        System.out.println("Evaluando a " + nombre);
    }
}

class EstudianteRegular extends Estudiante {

    public EstudianteRegular(String codigo, String nombre, double pensionBase, Curso curso) {
        super(codigo, nombre, pensionBase, curso);
    }

    @Override
    public double calcularMensualidad() {
        return getPensionBase();
    }

    @Override
    public void evaluar() {
        System.out.println("Estudiante regular: " + getNombre());
    }
}

class EstudianteBecado extends Estudiante {

    private double porcentajeBeca; // 0.5 = 50%

    public EstudianteBecado(String codigo, String nombre,
                            double pensionBase, Curso curso,
                            double porcentajeBeca) {
        super(codigo, nombre, pensionBase, curso);
        if (porcentajeBeca < 0 || porcentajeBeca > 1) {
            throw new IllegalArgumentException("Porcentaje de beca inválido");
        }
        this.porcentajeBeca = porcentajeBeca;
    }

    public double getPorcentajeBeca() {
        return porcentajeBeca;
    }

    public void setPorcentajeBeca(double porcentajeBeca) {
        if (porcentajeBeca < 0 || porcentajeBeca > 1) {
            throw new IllegalArgumentException("Porcentaje de beca inválido");
        }
        this.porcentajeBeca = porcentajeBeca;
    }

    @Override
    public double calcularMensualidad() {
        double descuento = getPensionBase() * porcentajeBeca;
        return getPensionBase() - descuento;
    }

    @Override
    public void evaluar() {
        System.out.println("Estudiante becado: " + getNombre()
                + " (beca " + (porcentajeBeca * 100) + "%)");
    }
}

class Curso {

    private String codigo;
    private String nombre;
    private int creditos;

    public Curso(String codigo, String nombre, int creditos) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCreditos() {
        return creditos;
    }
}
