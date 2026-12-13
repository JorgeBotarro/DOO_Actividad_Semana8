package data;

import model.CallCenter;
import model.GuiaTuristico;
import model.Registrable;
import model.Secretario;

import java.util.ArrayList;
import java.util.List;

/**
 * Utilidades varias para gestionar personas
 */
public class GestorPersonas implements GestorEntidades {

    /**
     * Genera dos de cada tipo de Persona, con datos de prueba
     *
     * @return Una lista de 6 personas, con cada permutacion de clase.
     */
    public static List<Registrable> generar() {
        List<Registrable> ps = new ArrayList<>();

        ps.add(new GuiaTuristico("Manuel Perez", 742_521.0d, "Punta Arenas"));
        ps.add(new GuiaTuristico("Francisca Nuñez", 723_874.0d, "Talcahuano"));
        ps.add(new CallCenter("Javier Moreno", 523_274.0d, 7.45d, 16.40d));
        ps.add(new CallCenter("Camila Suarez", 512_923.0d, 8.15d, 17.20d));
        ps.add(new Secretario("Osvaldo Reyes", 824_568.0d, "Desconocido"));
        ps.add(new Secretario("Peter Parker", 1_232_173.0d, "J.Jonah Jameson"));

        return ps;
    }
}
