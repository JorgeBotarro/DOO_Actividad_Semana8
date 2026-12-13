package data;

import model.Registrable;

import java.util.ArrayList;
import java.util.List;

public interface GestorEntidades {
    public static List<Registrable> generar() {
        return new ArrayList<>();
    }
}
