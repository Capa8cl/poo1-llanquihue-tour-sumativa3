package cl.llanquihuetour.model;

import cl.llanquihuetour.util.NumeroInvalidoException;
import cl.llanquihuetour.util.TextoVacioException;
import cl.llanquihuetour.util.ValidadorTextos;

/**
 *
 * Representa a la Excursión Cultural de Llanquihue Tour.
 * Heredada de la clase ServicioTuristico.
 */
public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;

    /**
     *
     * Constructor de la Excursión Cultural
     *
     * @param nombre          Nombre de la Excursión Cultural.
     * @param duracionHoras   Duración en horas de la Excursión Cultural.
     * @param duracionMinutos Duración en minutos de la Excursión Cultural.
     * @param lugarHistorico  Lugar Histórico de la Excursión Cultural.
     * @throws TextoVacioException     Si alguno de los campos de texto obligatorios viene vacío o null.
     * @throws NumeroInvalidoException Si el número es inválido.
     */
    public ExcursionCultural(String nombre, String duracionHoras, String duracionMinutos, String lugarHistorico) throws TextoVacioException, NumeroInvalidoException {
        super(nombre, duracionHoras, duracionMinutos);

        ValidadorTextos.validarNoVacio(lugarHistorico, "El Lugar Histórico");

        this.lugarHistorico = lugarHistorico;
    }

    /**
     *
     * Muestra la información de la Excursión Cultural.
     *
     * @return Información de la Excursión Cultural.
     */
    @Override
    public String mostrarInformacion() {
        return toString();
    }

    // Getters y Setters

    /**
     *
     * Obtiene el Lugar Histórico de la Excursión Cultural.
     *
     * @return Lugar Histórico.
     */
    public String getLugarHistorico() {
        return lugarHistorico;
    }

    /**
     *
     * Establece el Lugar Histórico de la Excursión Cultural.
     *
     * @param lugarHistorico Establece el Lugar Histórico.
     * @throws TextoVacioException Si el campo está vacío.
     */
    public void setLugarHistorico(String lugarHistorico) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(lugarHistorico, "El Lugar Histórico");
        this.lugarHistorico = lugarHistorico;
    }

    /**
     * Devuelve una representación en texto de la clase con todos sus atributos.
     *
     * @return Cadena de texto con la información detallada del objeto.
     */
    @Override
    public String toString() {
        return super.toString() + " Lugar Histórico: " + lugarHistorico;
    }
}
