
public class Main {
    public static void main(String[] args) {

        Mago m1 = new Mago("Darkar", 19, 300, 1000);
        Guerrero g1 = new Guerrero("antonia", 30, 300);

        System.out.println(m1.cargarMana());

        g1.habilidadEspecial();
    }
}