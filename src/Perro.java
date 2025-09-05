public class Perro extends Animal {
    private Collar collar;

    public Perro(String nombre, Collar collar) {
        super(nombre); // llama al constructor de Animal
        this.collar = collar;
    }

    @Override
    public void sonido() {
        System.out.println(nombre + " (perro): ¡Guau!");
    }

    // método propio de Perro
    public void traerPelota() {
        System.out.println(nombre + " trae la pelota.");
    }

    public Collar getCollar() { return collar; }
}

