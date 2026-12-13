package ui;

import model.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class EditorRegistrable extends JPanel {
    private Registrable registrable;
    private GridBagConstraints c = new GridBagConstraints();
    private int cols;

    private List<Runnable> edits = new ArrayList<>();

    EditorRegistrable(Registrable registrable) {
        this.registrable = registrable;
        this.c.gridx = 0;
        this.c.gridy = 0;
        this.cols = 16;

        setLayout(new GridBagLayout());

        switch (registrable) {
            // ServicioTuristico
            case ExcursionCultural _ -> editarExcursionCultural();
            case PaseoLacustre _ -> editarPaseoLacustre();
            case RutaGastronomica _ -> editarRutaGastronomica();
            // Vehiculo
            case Bus _ -> editarBus();
            case Automovil _ -> editarAutomovil();
            // Persona
            case GuiaTuristico _ -> editarGuiaTuristico();
            case CallCenter _ -> editarCallCenter();
            case Secretario _ -> editarSecretario();
            //
            default -> {
            }
        }
    }

    public Registrable run() {
        edits.forEach(Runnable::run);
        return registrable;
    }

    private JTextField editarTxt(String label) {
        c.gridx = 0;
        add(new JLabel(label), c);
        c.gridx = 1;
        JTextField txt = new JTextField(this.cols);
        add(txt, c);
        ++c.gridy;

        return txt;
    }

    //
    // Generar "Persona" editores
    //

    private void editarPersona() {
        if (registrable instanceof Persona p) {
            JTextField nombreTxt = editarTxt("Nombre");
            JTextField sueldoTxt = editarTxt("Sueldo");

            edits.add(() -> {
                p.setNombre(nombreTxt.getText());
                p.setSueldo(Double.parseDouble(sueldoTxt.getText()));
            });
        }
    }

    private void editarGuiaTuristico() {
        editarPersona();
        if (registrable instanceof GuiaTuristico gt) {
            JTextField ciudadTxt = editarTxt("Ciudad");

            edits.add(() -> {
                gt.setCiudad(ciudadTxt.getText());
            });
        }
    }

    private void editarCallCenter() {
        editarPersona();
        if (registrable instanceof CallCenter cc) {
            JTextField horaEntradaTxt = editarTxt("Hora de Entrada");
            JTextField horaSalidaTxt = editarTxt("Hora de Salida");

            edits.add(() -> {
                cc.setHoraEntrada(Double.parseDouble(horaEntradaTxt.getText()));
                cc.setHoraSalida(Double.parseDouble(horaSalidaTxt.getText()));
            });
        }
    }

    private void editarSecretario() {
        editarPersona();
        if (registrable instanceof Secretario s) {
            JTextField superiorTxt = editarTxt("Superior");

            edits.add(() -> {
                s.setSuperior(superiorTxt.getText());
            });
        }
    }

    //
    // Generar "Vehiculo" editores
    //

    private void editarVehiculo() {
        if (registrable instanceof Vehiculo v) {
            JTextField nombreTxt = editarTxt("Nombre");
            JTextField precioLtCombustibleTxt = editarTxt("Precio Lt de Combustible");
            JTextField precioHrViajeTxt = editarTxt("Precio Hr de Viaje");

            edits.add(() -> {
                v.setNombre(nombreTxt.getText());
                v.setPrecioLtCombustible(Double.parseDouble(precioLtCombustibleTxt.getText()));
                v.setPrecioHrViaje(Double.parseDouble(precioHrViajeTxt.getText()));
            });
        }
    }

    private void editarBus() {
        editarVehiculo();
        if (registrable instanceof Bus b) {
            JTextField tipoTxt = editarTxt("Tipo");
            JTextField capacidadTxt = editarTxt("Capacidad");
            JTextField pisosTxt = editarTxt("Pisos");

            edits.add(() -> {
                b.setTipo(tipoTxt.getText());
                b.setCapacidad(Integer.parseInt(capacidadTxt.getText()));
                b.setPisos(Integer.parseInt(pisosTxt.getText()));
            });
        }
    }

    private void editarAutomovil() {
        editarVehiculo();
        if (registrable instanceof Automovil a) {
            JTextField tipoTxt = editarTxt("Tipo");

            edits.add(() -> {
                a.setTipo(tipoTxt.getText());
            });
        }
    }

    //
    // Generar "Servicio" editores
    //

    private void editarServicioTuristico() {
        if (registrable instanceof ServicioTuristico st) {
            JTextField nombreTxt = editarTxt("Nombre");
            JTextField duracionHorasTxt = editarTxt("Duracion en Horas");

            edits.add(() -> {
                st.setNombre(nombreTxt.getText());
                st.setDuracionHoras(Double.parseDouble(duracionHorasTxt.getText()));
            });
        }
    }

    void editarExcursionCultural() {
        editarServicioTuristico();
        if (registrable instanceof ExcursionCultural ex) {
            JTextField lugarHistoricoTxt = editarTxt("Lugar Historico");

            edits.add(() -> {
                ex.setLugarHistorico(lugarHistoricoTxt.getText());
            });
        }
    }

    void editarPaseoLacustre() {
        editarServicioTuristico();
        if (registrable instanceof PaseoLacustre p) {
            JTextField tipoEmbarcacionTxt = editarTxt("Tipo de Embarcacion");

            edits.add(() -> {
                p.setTipoEmbarcacion(tipoEmbarcacionTxt.getText());
            });
        }
    }

    void editarRutaGastronomica() {
        editarServicioTuristico();
        if (registrable instanceof RutaGastronomica r) {
            JTextField numeroParadasTxt = editarTxt("Numero de Paradas");

            edits.add(() -> {
                r.setNumeroParadas(Integer.parseInt(numeroParadasTxt.getText()));
            });
        }
    }
}
