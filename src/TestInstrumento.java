import java.util.ArrayList;

public class TestInstrumento {
    //Metodo estatico presentar
    public static void presentar(Instrumento i) {
        i.tocar();
    }

    public static void main(String[] args) {
    //Hacemos el main
        Instrumento[] instrumentos = {
                new Guitarra("Guitarra eléctrica"),
                new Bateria("Batería"),
                new Instrumento("Instrumento genérico")
        };

        for (Instrumento instrumento : instrumentos) {

            instrumento.tocar();

            if (instrumento instanceof Bateria) {
                Bateria bateria = (Bateria) instrumento;
                bateria.golpearPlatillo();
            }
        }

        // instrumentos[1].golpearPlatillo();

        ArrayList<Instrumento> lista = new ArrayList<>();

        lista.add(new Guitarra("Acústica"));
        lista.add(new Bateria("Batería pequeña"));

        for (Instrumento instrumento : lista) {
            presentar(instrumento);
        }

        Instrumento guitarra = new Guitarra("Mi guitarra");

        try {
            Bateria bateria = (Bateria) guitarra;

        } catch (ClassCastException e) {
            System.out.println(
                    "No se puede convertir una Guitarra en Bateria."
            );
        }
    }
}
