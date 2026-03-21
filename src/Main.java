import Ejercicio01PresentacionPersonal.Persona;
import Ejercicio02MayorDeEdad.MayorDeEdad;
import Ejercicio3.Alumno;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Ejercicio01PresentacionPersonal" + '\n');

        List<Persona> personas = new ArrayList<>();
        personas.add(new Persona("Sebastian Valderrama Romero",23,"Ingenieria informatica",3,false));

        System.out.println(personas);

        System.out.println("Ejercicio02MayordeEdad" + '\n');
        List<MayorDeEdad> mayores = new ArrayList<>();
        mayores.add(new MayorDeEdad(24,"Juan Pérez"));

        System.out.println(mayores);

        System.out.println("Ejercicio03ClasificadorNotas" + '\n');
        List<Alumno> alumnos = new ArrayList<>();
        alumnos.add(new Alumno("María González", 5.8));

        System.out.println(alumnos);



    }
}