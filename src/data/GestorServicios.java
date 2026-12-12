package data;

import model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Utilidades varias para gestionar servicios turisticos
 */
public class GestorServicios implements GestorEntidades {

    /**
     * Genera dos de cada tipo de Servicio Turistico, con datos de prueba
     * @return Una lista de 8 servicios turisticos, con cada permutacion de clase.
     */
    public static List<Registrable> generar() {
        List<Registrable> st = new ArrayList<>();

        st.add(new ServicioTuristico("Prueba Base 1", 1.2d));
        st.add(new ServicioTuristico("Prueba Base 2", 1.7d));
        st.add(new ExcursionCultural("Prueba Ex 1", 2.1d, "Hanga Roa"));
        st.add(new ExcursionCultural("Prueba Ex 2", 1.0d, "Los Andes"));
        st.add(new PaseoLacustre("Prueba Pl 1", 0.7d, "Bote"));
        st.add(new PaseoLacustre("Prueba Pl 2", 6.8d, "Tanker"));
        st.add(new RutaGastronomica("Prueba Rg 1", 7.3d, 42));
        st.add(new RutaGastronomica("Prueba Rg 2", 5.9d, 128));

        return st;
    }
}
