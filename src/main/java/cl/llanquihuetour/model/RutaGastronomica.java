package cl.llanquihuetour.model;

import cl.llanquihuetour.util.NumeroInvalidoException;
import cl.llanquihuetour.util.TextoVacioException;
import cl.llanquihuetour.util.ValidadorNumeros;

/**
 * Representa a la Ruta Gastronómica de Llanquihue Tour.
 * Heredada de la clase ServicioTuristico.
 */
public class RutaGastronomica extends ServicioTuristico {
    private int numeroDeParadas;

    /**
     * Constructor de la Ruta Gastronómica.
     *
     * @param nombre          Nombre de la Ruta Gastronómica.
     * @param duracionHoras   Duración en horas de la Ruta Gastronómica (String).
     * @param duracionMinutos Duración en minutos de la Ruta Gastronómica (String).
     * @param numeroDeParadas Número de paradas culinarias de la ruta (int).
     * @throws TextoVacioException     Si alguno de los campos de texto obligatorios viene vacío o null.
     * @throws NumeroInvalidoException Si el número es inválido o menor a cero.
     */
    public RutaGastronomica(String nombre, String duracionHoras, String duracionMinutos, int numeroDeParadas) throws TextoVacioException, NumeroInvalidoException {
        super(nombre, duracionHoras, duracionMinutos);

        this.numeroDeParadas = ValidadorNumeros.validarNumParadas(numeroDeParadas);
    }

    /**
     * Muestra la información completa de la Ruta Gastronómica.
     *
     * @return Información detallada de la ruta con sus paradas culinarias.
     */
    @Override
    public String mostrarInformacion() {
        return toString();
    }

    // Getters y Setters

    /**
     * Obtiene el número de paradas culinarias de la Ruta Gastronómica.
     *
     * @return Número de paradas.
     */
    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    /**
     * Establece el número de paradas de la Ruta Gastronómica previo chequeo de rango.
     *
     * @param numeroDeParadas Cantidad de paradas gastronómicas a registrar (int).
     * @throws NumeroInvalidoException Si el número no es válido
     */
    public void setNumeroDeParadas(int numeroDeParadas) throws NumeroInvalidoException {
        Integer validado = ValidadorNumeros.validarNumParadas(numeroDeParadas);
        if (validado == null) {
            throw NumeroInvalidoException.numParadaInvalida();
        }
        this.numeroDeParadas = validado;
    }

    /**
     * Devuelve una representación en texto de la clase con todos sus atributos.
     *
     * @return Cadena de texto con la información detallada del objeto.
     */
    @Override
    public String toString() {
        return super.toString() + " Número de paradas: " + numeroDeParadas;
    }
}