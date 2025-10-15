public class Arquero extends Personaje {
    public Arquero(String nombre, int edad, int nivel){
        super(nombre, edad, nivel);
    }

    @Override
    public void accion(){
        System.out.println(getNombre() + " Dispara una flecha certera. ");
    }
}
