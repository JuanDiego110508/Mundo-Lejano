public class Guerrero extends Personaje {
    public Guerrero(String nombre, int edad, int nivel){
        super(nombre, edad, nivel);
    }

    @Override
    public void accion() {
        System.out.println(getNombre() + " Ataca con su espada. ");
    }
}