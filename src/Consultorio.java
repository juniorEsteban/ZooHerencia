public class Consultorio {
    private int numero;
    private String ubicacion;

    public Consultorio(int numero, String ubicacion) {
        this.numero = numero;
        this.ubicacion = ubicacion;
    }

    public String getDescripcion() {
        return "Consultorio " + numero + " - " + ubicacion;
    }
}
