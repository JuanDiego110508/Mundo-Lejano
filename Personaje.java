public abstract class Personaje {
    private String nombre;
    private int edad;
    private int nivel;

    public Personaje(String nombre, int edad, int nivel) {
        this.nombre = nombre;
        this.edad = edad;
        this.nivel = nivel;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNombre(String nombre) {
        if (!nombre.isEmpty()) {
            this.nombre = nombre;
        } else {
            System.out.print("El nombre no puede estar vacio. ");
        }
    }

    public void setEdad(int edad) {
        if (edad > 0) {
            this.edad = edad;
        } else {
            System.out.print("La edad debe ser positiva. ");
        }
    }

    public void setNivel(int nivel) {
        if (nivel >= 1 && nivel <= 100) {
            this.nivel = nivel;
        } else {
            System.out.print("El nivel debe estar entre 1 y 100. ");
        }
    }

    public abstract void accion();

    public void mostrarInfo(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Nivel: " + nivel);
    }
}
    
