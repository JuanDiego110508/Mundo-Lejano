public class Mago extends Personaje{
    public Mago(String nombre, int edad, int nivel){
        super(nombre, edad, nivel);
    }

    @Override
    public void accion(){
        System.out.println(getNombre() + " Lanzo un poderozo hechizo. ");
    }
}
