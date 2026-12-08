//Clase que extiende de Instrumento
public class Bateria extends Instrumento {
    //Creamos el constructor
    public Bateria(String nombre) {
        super(nombre);
    }
    //Sobreescribimos el metodo tocar
    @Override
    public void tocar() {
        System.out.println(getNombre() + ": ¡Suena la batería!");
    }
    //Hacemos el metodo golpearPalillo
    public void golpearPlatillo() {
        System.out.println("¡Crash! Platillo golpeado.");
    }
}
