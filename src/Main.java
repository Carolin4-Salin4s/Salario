import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //creando una instancia de Scanner
        Scanner cs = new Scanner(System.in);

        System.out.println("Ingresa tu nombre: ");
        String nombre = cs.nextLine();

        //usamos sout para imprimir mensaje en consola
        System.out.println("Ingrese su carrera: ");

       /* Declaramos una nueva varibale para quardar los datos que ingrese el usuario
       usamos la fucnion de nextLine para Leer cadenas que ingrese el usuario*/

        String carrera = cs.nextLine();
        System.out.println("Ingrese calificacion 1");
        int calificacion1 = cs.nextInt();
        System.out.println("Ingrese calificacion 2");
        int calificacion2 = cs.nextInt();
        System.out.println("Ingrese calificacion 3");
        int calificacion3 = cs.nextInt();


        System.out.println("Nombre del estudiante:" + nombre);
        System.out.println("Carrera del estudiante: " + carrera);

        int promedio = (calificacion1 + calificacion2 + calificacion3) / 3;

        if (promedio == 10) {

            System.out.println("Calificacion de exelencia");

        } else if (promedio >= 7) {

            System.out.println("Aprobaste");
        } else {

            System.out.println("Reprobaste");
        }
    }
}