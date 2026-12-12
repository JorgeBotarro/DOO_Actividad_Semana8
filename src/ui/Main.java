package ui;

import data.GestorPersonas;
import data.GestorServicios;
import data.GestorVehiculos;
import model.Registrable;

import java.util.List;

/**
 * Punto de entrada de Llanquihue Tour v4
 */
public class Main {

    void main() {
        List<Registrable> st = GestorServicios.generar();
        List<Registrable> vh = GestorVehiculos.generar();
        List<Registrable> ps = GestorPersonas.generar();

        System.out.println("========================================");
        System.out.println("Servicios Turisticos:");
        System.out.println("========================================");
        for(Registrable s: st){
            s.mostrarResumen();
            System.out.println("----------------------------------------");
        }

        System.out.println("========================================");
        System.out.println("Vehiculos:");
        System.out.println("========================================");
        for(Registrable v: vh){
            v.mostrarResumen();
            System.out.println("----------------------------------------");
        }

        System.out.println("========================================");
        System.out.println("Personas:");
        System.out.println("========================================");
        for(Registrable p: ps){
            p.mostrarResumen();
            System.out.println("----------------------------------------");
        }
    }
}
