public class Main {
    public static void main(String[] args) {
        Perro rocky = new Perro("Rocky", new Collar("Rojo"));
        Gato michi = new Gato("Misu");

        Veterinaria vet = new Veterinaria(new Consultorio(5, "Centro"));

        // Polimorfismo en acción
        vet.atender(rocky);
        vet.atender(michi);

        // Casting / instanceof
        Animal a = new Perro("Boby", new Collar("Azul"));
        if (a instanceof Perro) {
            Perro p = (Perro) a;  // casting
            p.traerPelota();      // método propio de Perro
            System.out.println("Color del collar: " + p.getCollar().getColor());
        }

        // Genéricos
        Caja<Animal> caja = new Caja<>();
        caja.guardar(michi);
        System.out.println("Hay en la caja: " + caja.obtener().getNombre());
    }
}
