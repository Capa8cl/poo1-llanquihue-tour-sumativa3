package cl.llanquihuetour.model;

import cl.llanquihuetour.util.NumeroInvalidoException;
import cl.llanquihuetour.util.TextoVacioException;
import cl.llanquihuetour.util.ValidadorNumeros;
import cl.llanquihuetour.util.ValidadorTextos;

/**
 *
 * Representa al Servicio Turístico de Llanquihue Tour
 */
public class ServicioTuristico {
    private String nombre;
    private int duracionHoras;
    private int duracionMinutos;

    /**
     *
     * Constructor del Servicio Turístico.
     *
     * @param nombre          Nombre del Servicio Turístico.
     * @param duracionHoras   Duración en horas del Servicio Turístico.
     * @param duracionMinutos Duración en minutos del Servicio Turístico.
     * @throws TextoVacioException     Si alguno de los campos de texto obligatorios viene vacío o null.
     * @throws NumeroInvalidoException Si el número es inválido.
     */
    public ServicioTuristico(String nombre, String duracionHoras, String duracionMinutos) throws TextoVacioException, NumeroInvalidoException {
        ValidadorTextos.validarNoVacio(nombre, "El nombre");

        this.nombre = nombre;
        this.duracionHoras = ValidadorNumeros.validarHoras(duracionHoras);
        this.duracionMinutos = ValidadorNumeros.validarMinutos(duracionMinutos);
    }

    /**
     *
     * Muestra la información del Servicio Turístico.
     *
     * @return Información del Servicio Turístico
     */
    public String mostrarInformacion() {
        return toString();
    }

    // Getters y Setters

    /**
     * Obtiene el nombre del servicio turístico.
     *
     * @return Nombre del servicio.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del servicio turístico y valida que no esté vacío.
     *
     * @param nombre Nuevo nombre del servicio.
     * @throws TextoVacioException Si el texto está vacío.
     */
    public void setNombre(String nombre) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(nombre, "El nombre");
        this.nombre = nombre;
    }

    /**
     * Obtiene las horas de duración del servicio.
     *
     * @return Cantidad de horas.
     */
    public int getDuracionHoras() {
        return duracionHoras;
    }

    /**
     * Establece las horas de duración y valida que no esté vacío.
     *
     * @param duracionHoras Horas de duración (int).
     * @throws NumeroInvalidoException Si el número no es válido.
     */
    public void setDuracionHoras(int duracionHoras) throws NumeroInvalidoException {
        this.duracionHoras = ValidadorNumeros.validarHoras(duracionHoras);
    }

    /**
     * Obtiene los minutos de duración del servicio.
     *
     * @return Cantidad de minutos.
     */
    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    /**
     * Establece los minutos de duración y valida que esté en el rango 0-59.
     *
     * @param duracionMinutos Minutos de duración (int).
     * @throws NumeroInvalidoException Si el número no es válido.
     */
    public void setDuracionMinutos(int duracionMinutos) throws NumeroInvalidoException {
        this.duracionMinutos = ValidadorNumeros.validarMinutos(duracionMinutos);
    }

    /**
     * Devuelve una representación en texto de la clase con todos sus atributos.
     *
     * @return Cadena de texto con la información detallada del objeto.
     */
    @Override
    public String toString() {
        return "Servicio Turístico: " + nombre + ". Duración: " + duracionHoras + " horas y " + duracionMinutos + " minutos.";
    }
}
