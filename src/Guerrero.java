public class Guerrero extends Personaje {

    public double furia;

    public Guerrero(String nombre, int edad, double furia) {
        super(nombre, edad);
        this.furia = furia;
    }

    public double getFuria() {
        return furia;
    }

    public void setFuria(double furia) {
        this.furia = furia;
    }

    @Override
    public void habilidadEspecial() {
        System.out.println("Las estadisticas han aumentado");
    }
}
