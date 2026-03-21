package Ejercicio01PresentacionPersonal;

public class Persona {

    private String nombre;
    private int edad;
    private String carrera;
    private int semestre;
    private boolean tieneExperienciaLaboral;

    public Persona(String nombre, int edad, String carrera, int semestre, boolean tieneExperienciaLaboral ) {
        this.nombre = nombre;
        this.edad = edad;
        this.carrera = carrera;
        this.semestre = semestre;
        this.tieneExperienciaLaboral = tieneExperienciaLaboral;
    }

    @Override
    public String toString() {

        String texto = tieneExperienciaLaboral ? "Sí" : "No"; //Busqué en google de cómo usarlo para que pudiera transformar de boolean a texto.

        return "=== Tarjeta de Presentación ===" + '\n' +
                "Nombre: " + nombre + '\n' +
                "Edad: " + edad + '\n' +
                "Carrera: " + carrera + '\n' +
                "Semestre: " + semestre + '\n' +
                "TieneExperienciaLaboral: " + texto + '\n';
    }
}
