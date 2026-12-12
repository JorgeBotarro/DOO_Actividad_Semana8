package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

/**
 * Utilidades varias para gestionar servicios turisticos
 */
public class GestorServicios {

    /**
     * Genera dos de cada tipo de Servicio Turistico, con datos de prueba
     * @return Una lista de 8 servicios turisticos, con cada permutacion de clase.
     */
    public static ServicioTuristico[] generarServiciosTuristicos() {
        ServicioTuristico[] st = new ServicioTuristico[8];

        st[0] = new ServicioTuristico("Prueba Base 1", 1.2d);
        st[1] = new ServicioTuristico("Prueba Base 2", 1.7d);
        st[2] = new ExcursionCultural("Prueba Ex 1", 2.1d, "Hanga Roa");
        st[3] = new ExcursionCultural("Prueba Ex 2", 1.0d, "Los Andes");
        st[4] = new PaseoLacustre("Prueba Pl 1", 0.7d, "Bote");
        st[5] = new PaseoLacustre("Prueba Pl 2", 6.8d, "Tanker");
        st[6] = new RutaGastronomica("Prueba Rg 1", 7.3d, 42);
        st[7] = new RutaGastronomica("Prueba Rg 2", 5.9d, 128);

        return st;
    }
}
