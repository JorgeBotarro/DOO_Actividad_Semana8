package ui;

import data.GestorPersonas;
import data.GestorServicios;
import data.GestorVehiculos;
import model.Registrable;

import java.util.ArrayList;
import java.util.List;

/**
 * Punto de entrada de Llanquihue Tour vFinal
 */
public class Main {

    void main() {
        List<Registrable> rs = new ArrayList<>();

        rs.addAll(GestorServicios.generar());
        rs.addAll(GestorVehiculos.generar());
        rs.addAll(GestorPersonas.generar());

        Editor editor = new Editor(rs);
    }
}
