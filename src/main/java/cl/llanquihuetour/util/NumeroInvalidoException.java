package cl.llanquihuetour.util;

/**
 *
 * Excepciones personalizadas para la validación de números.
 */
public class NumeroInvalidoException extends Exception {
    /**
     *
     * Construye nueva excepción con mensaje personalizado.
     *
     * @param mensaje Excepción del error.
     */
    public NumeroInvalidoException(String mensaje) {
        super(mensaje);
    }

    /**
     *
     * Genera la excepción asociada a las horas vacías.
     *
     * @return Excepción personalizada para las horas vacías.
     */
    public static NumeroInvalidoException horasVacio() {
        return new NumeroInvalidoException("El número de las horas no puede estar vacío.");
    }

    /**
     *
     * Genera la excepción asociada a los minutos vacíos.
     *
     * @return Excepción personalizada para los minutos vacíos.
     */
    public static NumeroInvalidoException minutosVacio() {
        return new NumeroInvalidoException("El número de los minutos no puede estar vacío.");
    }

    /**
     *
     * Genera la excepción asociada a un precio inválido.
     *
     * @return Excepción personalizada para los precios inválidos.
     */
    public static NumeroInvalidoException precioInvalido() {
        return new NumeroInvalidoException("El precio no es válido.");
    }

    /**
     *
     * Genera la excepción asociada a una parada inválida.
     *
     * @return Excepción personalizada para la parada inválida.
     */
    public static NumeroInvalidoException numParadaInvalida() {
        return new NumeroInvalidoException("El número de paradas no es válido.");
    }

}
