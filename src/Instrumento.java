public class Instrumento {
    //Creamos la variable y el constructor
    private String nombre;

    public Instrumento(String nombre) {
        this.nombre = nombre;
    }
    //Hacemos el metodo tocar
    public void tocar() {
        System.out.println(nombre + " está sonando.");
    }

    public String getNombre() {
        return nombre;
    }
}
