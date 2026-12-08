//Clase que extiende de Instrumento
public class Guitarra extends Instrumento {
    //Creamos el constructor
    public Guitarra(String nombre) {
        super(nombre);
    }
    //Sobreescribimos el metodo tocar
    @Override
    public void tocar() {
        System.out.println(getNombre() + ": ¡Rasgueo de guitarra!");
    }
}
