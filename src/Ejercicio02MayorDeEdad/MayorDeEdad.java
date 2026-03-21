package Ejercicio02MayorDeEdad;

public class MayorDeEdad {
    private int edad;
    private String nombre;

    public MayorDeEdad(int edad, String nombre) {
        this.edad = edad;
        this.nombre = nombre;
    }

    public String mayorEdad(){
        if (edad >= 18){
            System.out.println("Bienvenido/a," + nombre + '\n' +
                    "Puedes completar el trámite de forma autónoma.");
        } else {
            System.out.println("Bienvenido/a," + nombre + '\n' +
                    "Debes asistir con tu tutor legal para completar este trámite." + '\n' +
                    "Tu edad registrada: " + edad);
        }
        return null;
    }

    @Override
    public String toString() {
        return '\n' + mayorEdad() + '\n';
    }
}
