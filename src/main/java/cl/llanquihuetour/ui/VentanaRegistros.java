package cl.llanquihuetour.ui;

import cl.llanquihuetour.data.GestorEntidades;
import cl.llanquihuetour.model.*;
import cl.llanquihuetour.util.RutInvalidoException;
import cl.llanquihuetour.util.TextoVacioException;

import javax.swing.*;

/**
 *
 * Representa la Ventana de Registros (GUI) de Llanquihue Tour. Extiende de JFrame.
 */
public class VentanaRegistros extends JFrame {

    private JPanel panelPrincipal;
    private JLabel txtTitulo;
    private JPanel panelTop;
    private JTextArea txtSalida;
    private JPanel panelTipoRegistro;
    private JPanel panelSalida;
    private JComboBox cbxTipoRegistro;
    private JLabel txtTipoRegistro;
    private JButton btnGuardar;
    private JButton btnMostrar;
    private JButton btnLimpiar;
    private JButton btnSalir;
    private JPanel panelVehiculo;
    private JPanel panelGuiaTuristico;
    private JTextField inputMarcaVehiculo;
    private JLabel txtTipoVehiculo;
    private JTextField inputTipoVehiculo;
    private JLabel txtPatenteVehiculo;
    private JTextField inputPatenteVehiculo;
    private JLabel txtModeloVehiculo;
    private JTextField inputModeloVehiculo;
    private JLabel txtNombreGuiaTuristico;
    private JLabel txtMarcaVehiculo;
    private JTextField inputNombreGuiaTuristico;
    private JLabel txtApellidoGuiaTuristico;
    private JTextField inputApellidoGuiaTuristico;
    private JLabel txtRutGuiaTuristico;
    private JTextField inputRutGuiaTuristico;
    private JLabel txtCorreoGuiaTuristico;
    private JTextField inputCorreoGuiaTuristico;
    private JLabel txtTelefonoGuiaTuristico;
    private JTextField inputTelefonoGuiaTuristico;
    private JLabel txtIdGuiaTuristico;
    private JTextField inputIdGuiaTuristico;
    private JLabel txtCargoGuiaTuristico;
    private JTextField inputCargoGuiaTuristico;
    private JLabel txtCertificadoGuiaTuristico;
    private JCheckBox inputCheckCertificadoGuiaTuristico;
    private JLabel txtCalleDireccionGuiaTuristico;
    private JTextField inputCalleDireccionGuiaTuristico;
    private JLabel txtNumeroDireccionGuiaTuristico;
    private JTextField inputNumeroDireccionGuiaTuristico;
    private JLabel txtCiudadDireccionGuiaTuristico;
    private JTextField inputCiudadDireccionGuiaTuristico;
    private JLabel txtRegionDireccionGuiaTuristico;
    private JTextField inputRegionDireccionGuiaTuristico;
    private JPanel panelColaboradorExterno;
    private JLabel txtDireccionGuiaTuristico;
    private JPanel panelDireccionGuiaTur;
    private JPanel panelTituloDireccionGuiaTur;
    private JPanel panelTituloDireccionColab;
    private JPanel panelDireccionColab;
    private JPanel panelInfoRegistros;
    private JLabel txtNombreColaboradorExterno;
    private JTextField inputNombreColaboradorExterno;
    private JLabel txtApellidoColaboradorExterno;
    private JTextField inputApellidoColaboradorExterno;
    private JLabel txtRutColaboradorExterno;
    private JTextField inputRutColaboradorExterno;
    private JLabel txtCorreoColaboradorExterno;
    private JTextField inputCorreoColaboradorExterno;
    private JLabel txtTelefonoColaboradorExterno;
    private JTextField inputTelefonoColaboradorExterno;
    private JLabel txtEmpresaColaboradorExterno;
    private JTextField inputEmpresaColaboradorExterno;
    private JLabel txtServicioColaboradorExterno;
    private JTextField inputServicioColaboradorExterno;
    private JLabel txtCalleDireccionColaboradorExterno;
    private JTextField inputCalleDireccionColaboradorExterno;
    private JLabel txtNumeroDireccionColaboradorExterno;
    private JTextField inputNumeroDireccionColaboradorExterno;
    private JLabel txtCiudadDireccionColaboradorExterno;
    private JTextField inputCiudadDireccionColaboradorExterno;
    private JLabel txtRegionDireccionColaboradorExterno;
    private JTextField inputRegionDireccionColaboradorExterno;
    private JLabel txtDireccionColaboradorExterno;
    private JPanel panelTextoTituloSalida;
    private JPanel panelBotones;
    private GestorEntidades gestor;

    /**
     *
     * Inicializa la ventana con el gestor de entidades
     *
     * @param gestor Instancia para la gestión de datos.
     */
    public VentanaRegistros(GestorEntidades gestor) {
        this.gestor = gestor;
        Configuracion();
    }

    /**
     *
     * Configuración inicial de la GUI.
     */
    private void Configuracion() {
        setContentPane(panelPrincipal);
        setTitle("Registros | Llanquihue Tour");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        txtSalida.setEditable(false);

        panelVehiculo.setVisible(false);
        panelGuiaTuristico.setVisible(false);
        panelColaboradorExterno.setVisible(false);

        // Datos ComboBox cbxTipoRegistro
        cbxTipoRegistro.addItem("Seleccione una opción...");
        cbxTipoRegistro.addItem("Vehículo");
        cbxTipoRegistro.addItem("Guía Turístico");
        cbxTipoRegistro.addItem("Colaborador Externo");

        cbxTipoRegistro.addActionListener(e -> gestionarVisibilidad());

        btnGuardar.addActionListener(e -> guardarRegistro());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnSalir.addActionListener(e -> {
            int confirmarSalir = JOptionPane.showConfirmDialog(this, "¿Está seguro que desea salir?", "Confirmar salida",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirmarSalir == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
        btnMostrar.addActionListener(e -> txtSalida.setText(gestor.obtenerResumenParaGUI()));
    }

    /**
     *
     * Muestra y oculta paneles de cada selección del tipo de dato a guardar.
     */
    private void gestionarVisibilidad() {
        String seleccion = (String) cbxTipoRegistro.getSelectedItem();

        panelVehiculo.setVisible("Vehículo".equals(seleccion));
        panelGuiaTuristico.setVisible("Guía Turístico".equals(seleccion));
        panelColaboradorExterno.setVisible("Colaborador Externo".equals(seleccion));

        panelInfoRegistros.revalidate();
        panelInfoRegistros.repaint();
    }


    /**
     *
     * Agrega los datos al registro.
     */
    private void guardarRegistro() {

        try {
            String seleccion = (String) cbxTipoRegistro.getSelectedItem();

            if ("Seleccione una opción...".equals(seleccion)) {
                JOptionPane.showMessageDialog(this, "Por favor, selecciona una opción.");
                return;
            }

            if ("Vehículo".equals(seleccion)) {
                guardarVehiculo();
            }

            if ("Guía Turístico".equals(seleccion)) {
                guardarGuiaTuristico();
            }

            if ("Colaborador Externo".equals(seleccion)) {
                guardarColaboradorExterno();
            }

            JOptionPane.showMessageDialog(this, "Registro guardado exitosamente.");
            limpiarCampos();
            txtSalida.setText(gestor.obtenerResumenParaGUI());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     *
     * Guarda el vehículo.
     *
     * @throws TextoVacioException Si el texto está vacío.
     */
    private void guardarVehiculo() throws TextoVacioException {
        String patente = inputPatenteVehiculo.getText();
        String marca = inputMarcaVehiculo.getText();
        String modelo = inputModeloVehiculo.getText();
        String tipo = inputTipoVehiculo.getText();

        Vehiculo vehiculo = new Vehiculo(patente, modelo, marca, tipo);
        gestor.agregarRegistro(vehiculo);

    }

    /**
     *
     * Guarda el Guía Turístico.
     *
     * @throws TextoVacioException  Si el texto está vacío.
     * @throws RutInvalidoException Si el RUT es inválido.
     */
    private void guardarGuiaTuristico() throws TextoVacioException, RutInvalidoException {
        Rut rutGuia = new Rut(inputRutGuiaTuristico.getText().trim());

        String nombre = inputNombreGuiaTuristico.getText();
        String apellido = inputApellidoGuiaTuristico.getText();
        String correo = inputCorreoGuiaTuristico.getText();
        String telefono = inputTelefonoGuiaTuristico.getText();
        String idEmp = inputIdGuiaTuristico.getText();
        String cargo = inputCargoGuiaTuristico.getText();
        boolean tieneCertificado = inputCheckCertificadoGuiaTuristico.isSelected();

        Direccion direccion = crearDireccion(
                inputCalleDireccionGuiaTuristico,
                inputNumeroDireccionGuiaTuristico,
                inputCiudadDireccionGuiaTuristico,
                inputRegionDireccionGuiaTuristico);

        GuiaTuristico guia = new GuiaTuristico(nombre, apellido, rutGuia, telefono, direccion, correo, idEmp, cargo, tieneCertificado);
        gestor.agregarRegistro(guia);

    }

    /**
     *
     * Guarda el Colaborador Externo.
     *
     * @throws TextoVacioException  Si el texto está vacío.
     * @throws RutInvalidoException Si el RUT es inválido.
     */
    private void guardarColaboradorExterno() throws TextoVacioException, RutInvalidoException {
        Rut rutColaborador = new Rut(inputRutColaboradorExterno.getText().trim());

        String nombre = inputNombreColaboradorExterno.getText();
        String apellido = inputApellidoColaboradorExterno.getText();
        String correo = inputCorreoColaboradorExterno.getText();
        String telefono = inputTelefonoColaboradorExterno.getText();
        String empresa = inputEmpresaColaboradorExterno.getText();
        String servicio = inputServicioColaboradorExterno.getText();

        Direccion direccion = crearDireccion(
                inputCalleDireccionColaboradorExterno,
                inputNumeroDireccionColaboradorExterno,
                inputCiudadDireccionColaboradorExterno,
                inputRegionDireccionColaboradorExterno);

        ColaboradorExterno colaboradorExterno = new ColaboradorExterno(nombre, apellido, rutColaborador, telefono, direccion, correo, empresa, servicio);
        gestor.agregarRegistro(colaboradorExterno);

    }

    /**
     *
     * Crea un objeto dirección a partir de los campos de texto.
     *
     * @param calle  Calle de la dirección (campo de texto).
     * @param numero Número de la dirección (campo de texto).
     * @param ciudad Ciudad de la dirección (campo de texto).
     * @param region Región de la dirección (campo de texto).
     * @return Instancia de Dirección con los datos ingresados.
     * @throws TextoVacioException Si el texto está vacío.
     */
    private Direccion crearDireccion(JTextField calle, JTextField numero, JTextField ciudad, JTextField region) throws TextoVacioException {
        return new Direccion(
                calle.getText(),
                numero.getText(),
                ciudad.getText(),
                region.getText()
        );
    }

    /**
     *
     * Limpia los campos del formulario, ComboBox y del área de textos.
     */
    private void limpiarCampos() {
        cbxTipoRegistro.setSelectedIndex(0);

        // Limpiar Vehículo
        inputPatenteVehiculo.setText("");
        inputMarcaVehiculo.setText("");
        inputModeloVehiculo.setText("");
        inputTipoVehiculo.setText("");

        // Limpiar Guía Turístico
        inputNombreGuiaTuristico.setText("");
        inputApellidoGuiaTuristico.setText("");
        inputRutGuiaTuristico.setText("");
        inputCorreoGuiaTuristico.setText("");
        inputTelefonoGuiaTuristico.setText("");
        inputIdGuiaTuristico.setText("");
        inputCargoGuiaTuristico.setText("");
        inputCalleDireccionGuiaTuristico.setText("");
        inputNumeroDireccionGuiaTuristico.setText("");
        inputCiudadDireccionGuiaTuristico.setText("");
        inputRegionDireccionGuiaTuristico.setText("");
        inputCheckCertificadoGuiaTuristico.setSelected(false);

        // Limpiar Colaborador Externo
        inputNombreColaboradorExterno.setText("");
        inputApellidoColaboradorExterno.setText("");
        inputRutColaboradorExterno.setText("");
        inputCorreoColaboradorExterno.setText("");
        inputTelefonoColaboradorExterno.setText("");
        inputEmpresaColaboradorExterno.setText("");
        inputServicioColaboradorExterno.setText("");
        inputCalleDireccionColaboradorExterno.setText("");
        inputNumeroDireccionColaboradorExterno.setText("");
        inputCiudadDireccionColaboradorExterno.setText("");
        inputRegionDireccionColaboradorExterno.setText("");

        // Limpiar
        txtSalida.setText("");
    }

}
