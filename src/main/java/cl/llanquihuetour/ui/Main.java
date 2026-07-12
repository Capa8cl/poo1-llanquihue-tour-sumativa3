package cl.llanquihuetour.ui;

import cl.llanquihuetour.data.GestorEntidades;

import javax.swing.*;

/**
 *
 * Sistema de gestión Llanquihue Tour
 *
 * @author Fabrizio Fernandini.
 * @version 1.8
 */
public class Main {

    /**
     *
     * Clase principal del sistema de Llanquihue Tour.
     *
     * @param args Argumentos.
     */
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
        }

        GestorEntidades gestor = new GestorEntidades();

        SwingUtilities.invokeLater(() -> {
            VentanaRegistros ventana = new VentanaRegistros(gestor);
            ventana.setVisible(true);
        });
    }
}