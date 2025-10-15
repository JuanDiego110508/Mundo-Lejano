public class Main {
    public static void main(String[] args) {
        Personaje p1 = new Guerrero("Juan", 25, 34);
        Personaje p2 = new Mago("Merlin", 67, 75);
        Personaje p3 = new Arquero("Bartolomeo", 52, 48);

        p1.mostrarInfo();
        p1.accion();

        System.out.println("----------------------------------------");

        p2.mostrarInfo();
        p2.accion();

        System.out.println("----------------------------------------");

        p3.mostrarInfo();
        p3.accion();
    }
}
