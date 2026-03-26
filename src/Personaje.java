public abstract class Personaje {

    protected String nombre;
    protected int edad;

    public Personaje() {
    }

    public Personaje(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Personaje{" +
                "nombre='" + nombre + '\'' +
                ", edad='" + edad + '\'' +
                '}';
    }

    public  void moverse(){

        System.out.println("El personaje se esta moviendo");
    }

    public abstract void habilidadEspecial();
}
