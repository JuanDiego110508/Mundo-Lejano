import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Crear personaje. ");
        System.out.println("Elije el tipo de personaje: ");
        System.out.println("1. Guerrero ");
        System.out.println("2. Mago ");
        System.out.println("3. Arquero ");
        System.out.println("Opcion: ");
        int opcion = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Ingrese el nombre del personaje: ");
        String nombre = scanner.nextLine();

        System.out.println("Ingrese la edad del personaje: ");
        int edad = scanner.nextInt();

        System.out.println("Ingrese el nivel del personaje: ");
        int nivel = scanner.nextInt();

        Personaje personaje = null;

        if (opcion == 1) {
            personaje = new Guerrero(nombre, edad, nivel);
        } else if(opcion == 2){
            personaje = new Mago(nombre, edad, nivel);
        } else if (opcion == 3) {
            personaje = new Arquero(nombre, edad, nivel);
        } else {
            System.out.println("Opcion invalida, no se creo ningun personaje. ");
        }

        if (personaje != null) {
            personaje.mostrarInfo();
            personaje.accion();
        }
        scanner.close();
    }
}
