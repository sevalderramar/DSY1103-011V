package Ejercicio3;

public class Alumno {

    private String nombreAlumno;
    private double nota;

    public Alumno(String nombreAlumno, double nota) {
        this.nombreAlumno = nombreAlumno;
        this.nota = nota;
    }

    public void clasificasion(double nota){
        if (nota >= 6.0){
            System.out.println("Excelente");
        } else if (nota >= 5.0){
            System.out.println("Bueno");
        } else if (nota >= 4.0){
            System.out.println("Suficiente");
        } else if (nota >= 1.0){
            System.out.println("Reprobado");
        }
    }

    public void mensaje(double nota){
        if (nota >= 6.0){
            System.out.println("¡Felicitaciones! Rendimiento sobresaliente.");
        } else if (nota >= 5.0){
            System.out.println("Buen trabajo, sigue así.");
        } else if (nota >= 4.0){
            System.out.println("Aprobado, pero puedes mejorar.");
        } else if (nota >= 1.0){
            System.out.println("No aprobaste. Debes rendir el examen de repetición.");
        }
    }

    @Override
    public String toString() {   //No me alcanzó el tiempo para resolver el print de los datos :( se intentó
        return  "Nombre: " + nombreAlumno + '\n'
                + "Nota: " + nota + '\n'
                + "Estado: " + clasificasion() + '\n'
                + "Mensaje: " + mensaje() + '\n';
    }
}
