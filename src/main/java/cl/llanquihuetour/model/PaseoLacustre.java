package cl.llanquihuetour.model;

import cl.llanquihuetour.util.NumeroInvalidoException;
import cl.llanquihuetour.util.TextoVacioException;
import cl.llanquihuetour.util.ValidadorTextos;

/**
 *
 * Representa a los Paseos Lacustres de Llanquihue Tour.
 * Heredada de la clase ServicioTuristico.
 */
public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;


    /**
     *
     * Constructor de Paseo Lacustre.
     *
     * @param nombre          Nombre del Paseo Lacustre.
     * @param duracionHoras   Duración en horas del Paseo Lacustre.
     * @param duracionMinutos Duración en minutos del Paseo Lacustre.
     * @param tipoEmbarcacion Tipo de Embarcación del Paseo Lacustre.
     * @throws TextoVacioException     Si alguno de los campos de texto obligatorios viene vacío o null.
     * @throws NumeroInvalidoException Si el número es inválido.
     */
    public PaseoLacustre(String nombre, String duracionHoras, String duracionMinutos, String tipoEmbarcacion) throws TextoVacioException, NumeroInvalidoException {
        super(nombre, duracionHoras, duracionMinutos);
        ValidadorTextos.validarNoVacio(tipoEmbarcacion, "El Tipo de Embarcación");
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    /**
     *
     * Muestra la información del Tipo de Embarcación.
     *
     * @return Información del Tipo de Embarcación.
     */
    @Override
    public String mostrarInformacion() {
        return toString();
    }

    // Getters y Setters

    /**
     * Obtiene el Tipo de embarcación del Paseo Lacustre.
     *
     * @return Tipo de Embarcación.
     */
    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    /**
     * Establece el Tipo de Embarcación del Paseo Lacustre y valida que no esté vacío.
     *
     * @param tipoEmbarcacion Nuevo Tipo de Embarcación.
     * @throws TextoVacioException Si el texto está vacío.
     */
    public void setTipoEmbarcacion(String tipoEmbarcacion) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(tipoEmbarcacion, "El Tipo de Embarcación");
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    @Override
    public String toString() {
        return super.toString() + " Tipo de Embarcación: " + tipoEmbarcacion;
    }
}
