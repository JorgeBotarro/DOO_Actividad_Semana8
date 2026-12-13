package ui;

import model.*;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.util.List;

public class Editor extends JFrame {
    private final DefaultListModel<Registrable> regsLstMdl = new DefaultListModel<>();

    private final JTextArea regsTxt = new JTextArea();

    Editor(List<Registrable> registrables) {
        registrables.forEach(regsLstMdl::addElement);

        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(4, 4));

        JPanel btnsPnl = new JPanel();
        {
            btnsPnl.setLayout(new GridBagLayout());
            GridBagConstraints c = new GridBagConstraints();
            c.fill = GridBagConstraints.HORIZONTAL;
            c.gridwidth = 1;
            c.gridheight = 1;

            {
                c.gridx = 0;

                JLabel tituloLbl = new JLabel("Personas", SwingConstants.CENTER);
                tituloLbl.setFont(new Font("Arial", Font.BOLD, 20));
                c.gridy = 0;
                btnsPnl.add(tituloLbl, c);

                String addGuiaTuristicoTitle = "Agregar Guia Turistico";
                JButton addGuiaTuristicoBtn = new JButton(addGuiaTuristicoTitle);
                addGuiaTuristicoBtn.addActionListener(e ->
                        addRegistrable(addGuiaTuristicoTitle, new GuiaTuristico()));
                c.gridy = 1;
                btnsPnl.add(addGuiaTuristicoBtn, c);

                String addCallCenterTitle = "Agregar Call Center";
                JButton addCallCenterBtn = new JButton(addCallCenterTitle);
                addCallCenterBtn.addActionListener(e ->
                        addRegistrable(addCallCenterTitle, new CallCenter()));
                c.gridy = 2;
                btnsPnl.add(addCallCenterBtn, c);

                String addSecretarioTitle = "Agregar Secretario";
                JButton addSecretarioBtn = new JButton(addSecretarioTitle);
                addSecretarioBtn.addActionListener(e ->
                        addRegistrable(addSecretarioTitle, new Secretario()));
                c.gridy = 3;
                btnsPnl.add(addSecretarioBtn, c);
            }

            {
                c.gridx = 1;

                JLabel tituloLbl = new JLabel("Servicios Turisticos", SwingConstants.CENTER);
                tituloLbl.setFont(new Font("Arial", Font.BOLD, 20));
                c.gridy = 0;
                btnsPnl.add(tituloLbl, c);

                String addExcursionCulturalTitle = "Agregar Excursion Cultural";
                JButton addExcursionCulturalBtn = new JButton(addExcursionCulturalTitle);
                addExcursionCulturalBtn.addActionListener(e ->
                        addRegistrable(addExcursionCulturalTitle, new ExcursionCultural()));
                c.gridy = 1;
                btnsPnl.add(addExcursionCulturalBtn, c);

                String addPaseoLacustreTitle = "Agregar Paseo Lacustre";
                JButton addPaseoLacustreBtn = new JButton(addPaseoLacustreTitle);
                addPaseoLacustreBtn.addActionListener(e ->
                        addRegistrable(addPaseoLacustreTitle, new PaseoLacustre()));
                c.gridy = 2;
                btnsPnl.add(addPaseoLacustreBtn, c);

                String addRutaGastronomicaTitle = "Agregar Ruta Gastronomica";
                JButton addRutaGastronomicaBtn = new JButton(addRutaGastronomicaTitle);
                addRutaGastronomicaBtn.addActionListener(e ->
                        addRegistrable(addRutaGastronomicaTitle, new RutaGastronomica()));
                c.gridy = 3;
                btnsPnl.add(addRutaGastronomicaBtn, c);
            }

            {
                c.gridx = 2;

                JLabel tituloLbl = new JLabel("Vehiculos", SwingConstants.CENTER);
                tituloLbl.setFont(new Font("Arial", Font.BOLD, 20));
                c.gridy = 0;
                btnsPnl.add(tituloLbl, c);

                String addBusTitle = "Agregar Bus";
                JButton addBusBtn = new JButton(addBusTitle);
                addBusBtn.addActionListener(e ->
                        addRegistrable(addBusTitle, new Bus()));
                c.gridy = 1;
                btnsPnl.add(addBusBtn, c);

                String addAutomovilTitle = "Agregar Automovil";
                JButton addAutomovilBtn = new JButton(addAutomovilTitle);
                addAutomovilBtn.addActionListener(e ->
                        addRegistrable(addAutomovilTitle, new Automovil()));
                c.gridy = 2;
                btnsPnl.add(addAutomovilBtn, c);
            }

            add(btnsPnl, BorderLayout.NORTH);
        }

        JPanel viewPnl = new JPanel();
        {
            viewPnl.setLayout(new BorderLayout(4, 4));

            JLabel tituloLbl = new JLabel("Registrables", SwingConstants.CENTER);
            tituloLbl.setFont(new Font("Arial", Font.BOLD, 20));
            viewPnl.add(tituloLbl, BorderLayout.NORTH);

            JSplitPane pairPnl = new JSplitPane();
            {
                JList<Registrable> regsLst = new JList<>(regsLstMdl);
                {
                    regsLst.setCellRenderer(new DefaultListCellRenderer() {
                        @Override
                        public Component getListCellRendererComponent(JList list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                            String val;

                            switch (value) {
                                case Automovil v -> val = "\uD83D\uDE97 " + v.getNombre();
                                case Bus v -> val = "\uD83D\uDE8C " + v.getNombre();
                                case CallCenter v -> val = "\uD83D\uDCDE " + v.getNombre();
                                case ExcursionCultural v -> val = "\uD83C\uDF0D " + v.getNombre();
                                case GuiaTuristico v -> val = "\uD83D\uDDFA️ " + v.getNombre();
                                case PaseoLacustre v -> val = "\uD83D\uDEF6 " + v.getNombre();
                                case RutaGastronomica v -> val = "\uD83C\uDF54 " + v.getNombre();
                                case Secretario v -> val = "\uD83D\uDCDD " + v.getNombre();
                                case null, default -> val = "❓ ???";
                            }

                            JLabel l = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                            l.setText(val);
                            return l;
                        }
                    });
                }
                JScrollPane listScr = new JScrollPane(regsLst);
                pairPnl.setLeftComponent(listScr);

                {
                    regsTxt.setEditable(false);

                    regsLst.addListSelectionListener(new ListSelectionListener() {
                        @Override
                        public void valueChanged(ListSelectionEvent e) {
                            regsTxt.setText("");
                            regsTxt.append("========================================\n");
                            regsTxt.append(" Resumen\n");
                            regsTxt.append("========================================\n");
                            for (Registrable reg : regsLst.getSelectedValuesList()) {
                                regsTxt.append(reg.mostrarResumen());
                                regsTxt.append("========================================\n");
                            }
                        }
                    });
                }
                JScrollPane regsScr = new JScrollPane(regsTxt);
                regsScr.setPreferredSize(new Dimension(600, Integer.MAX_VALUE));
                pairPnl.setRightComponent(regsScr);

                pairPnl.setResizeWeight(0.2);
                pairPnl.setDividerLocation(0.2);
            }
            viewPnl.add(pairPnl, BorderLayout.CENTER);

            add(viewPnl, BorderLayout.CENTER);
        }

        setVisible(true);
    }

    private void addRegistrable(String title, Registrable registrable) {
        EditorRegistrable editor = new EditorRegistrable(registrable);
        int response = JOptionPane.showConfirmDialog(
                this, editor, title, JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (response != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            regsLstMdl.addElement(editor.run());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
