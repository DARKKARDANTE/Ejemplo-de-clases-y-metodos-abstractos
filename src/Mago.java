public class Mago extends Personaje {
    public double poderHabilidad;
    public double mana;

    public Mago(String nombre, int edad, double poderHabilidad, double mana) {
        super(nombre, edad);
        this.poderHabilidad = poderHabilidad;
        this.mana = mana;
    }

    public double getPoderHabilidad() {
        return poderHabilidad;
    }

    public void setPoderHabilidad(double poderHabilidad) {
        this.poderHabilidad = poderHabilidad;
    }

    public double getMana() {
        return mana;
    }

    public void setMana(double mana) {
        this.mana = mana;
    }

    @Override
    public void habilidadEspecial() {
        System.out.println("FIREBAAAALL!🔥🔥🔥");
    }

    public double cargarMana(){
        double nuevoMana;
        nuevoMana = mana + 10;
        return nuevoMana;
    }
}
