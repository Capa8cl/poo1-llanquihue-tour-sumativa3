package cl.llanquihuetour.model;

import cl.llanquihuetour.util.TextoVacioException;

/**
 *
 * Representa al Guía de Llanquihue Tour.
 * Heredada de la clase Persona.
 */
public class GuiaTuristico extends Empleado implements Registrable {
    private boolean certificado;

    /**
     *
     * Constructor del Guía de Llanquihue Tour.
     *
     * @param nombre      Nombre del guía.
     * @param apellido    Apellido del guía.
     * @param rut         RUT del guía.
     * @param telefono    Teléfono del guía.
     * @param direccion   Dirección del guía.
     * @param correo      Correo electrónico del guía.
     * @param idEmpleado  Identificador único del guía.
     * @param cargo       Cargo del guía.
     * @param certificado Indica si el guía posee o no certificación.
     * @throws TextoVacioException Si alguno de los campos de texto obligatorios viene vacío o null.
     */
    public GuiaTuristico(String nombre, String apellido, Rut rut, String telefono, Direccion direccion,
                         String correo, String idEmpleado, String cargo, boolean certificado) throws TextoVacioException {
        super(nombre, apellido, rut, telefono, direccion, correo, idEmpleado, cargo);

        this.certificado = certificado;
    }

    /**
     *
     * Muestra el resumen del vehículo.
     *
     * @return Resumen.
     */
    @Override
    public String mostrarResumen() {
        String estadoCertificado = isCertificado() ? "Está certificado." : "No está certificado.";
        return "Nombre: " + getNombre() + " " + getApellido() + ". Cargo: " + getCargo() + ". " + estadoCertificado;
    }

    /**
     *
     * Muestra la información del guía.
     *
     * @return Datos del guía separados por salto de línea.
     */
    @Override
    public String mostrarInformacion() {
        return toString();
    }

    // Getters y Setters

    /**
     *
     * Obtiene el estado de la certificación del guía.
     *
     * @return Estado de la certificación del guía.
     */
    public boolean isCertificado() {
        return certificado;
    }

    /**
     *
     * Establece el estado de la certificación del guía.
     *
     * @param certificado Establece el estado de la certificación del guía.
     */
    public void setCertificado(boolean certificado) {
        this.certificado = certificado;
    }

    /**
     * Devuelve una representación en texto de la clase con todos sus atributos.
     *
     * @return Cadena de texto con la información detallada del objeto.
     */
    @Override
    public String toString() {
        String textoCertificado = "";
        if (certificado) {
            textoCertificado = "Está certificado";
        } else {
            textoCertificado = "No está certificado";
        }

        return super.mostrarInformacion() + " Certificado: " + textoCertificado;
    }
}
