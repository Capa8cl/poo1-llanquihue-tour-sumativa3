package cl.llanquihuetour.util;

/**
 *
 * Clase auxiliar que contiene métodos de validación de números para Llanquihue Tour.
 */
public class ValidadorNumeros {

    /**
     *
     * Valida que las horas no estén vacías, sean numéricas y no negativas.
     *
     * @param horasString Hora a validar (String).
     * @return El número validado como int.
     * @throws NumeroInvalidoException Si el formato es incorrecto, está vacío o es negativo.
     */
    public static int validarHoras(String horasString) throws NumeroInvalidoException {
        if (horasString == null || horasString.trim().isEmpty()) {
            throw NumeroInvalidoException.horasVacio();
        }

        try {
            return validarHoras(Integer.parseInt(horasString.trim()));
        } catch (NumberFormatException e) {
            throw new NumeroInvalidoException("La hora debe ser un número válido.");
        }
    }

    /**
     *
     * Valida que la hora recibida como int no sea un número negativo.
     *
     * @param horasInt Hora a validar (int).
     * @return El número validado (int).
     * @throws NumeroInvalidoException Si el número es negativo
     */
    public static int validarHoras(int horasInt) throws NumeroInvalidoException {
        if (horasInt < 0) {
            throw new NumeroInvalidoException("El número de horas no puede ser negativo.");
        }
        return horasInt;
    }

    /**
     * Valida que los minutos no estén vacíos, sean entero y estén entre 0 y 59.
     *
     * @param minutosString Minutos a validar (String).
     * @return Devuelve el número de minutos como int.
     * @throws NumeroInvalidoException Si el número no es válido.
     */
    public static int validarMinutos(String minutosString) throws NumeroInvalidoException {
        if (minutosString == null || minutosString.trim().isEmpty()) {
            throw NumeroInvalidoException.minutosVacio();
        }

        try {
            int minutosInt = Integer.parseInt(minutosString.trim());
            return validarMinutos(minutosInt);
        } catch (NumberFormatException e) {
            throw new NumeroInvalidoException("La duración en minutos debe ser un número entero válido.");
        }
    }

    /**
     * Valida que los minutos recibidos como int se encuentren en el rango de 0 a 59.
     *
     * @param minutosInt Minutos a validar (int).
     * @return El número validado (int).
     * @throws NumeroInvalidoException Si está fuera de rango.
     */
    public static int validarMinutos(int minutosInt) throws NumeroInvalidoException {
        if (minutosInt < 0 || minutosInt > 59) {
            throw new NumeroInvalidoException("El número de los minutos debe estar entre 0 y 59.");
        }
        return minutosInt;
    }

    /**
     *
     * Valida el número del precio recibido como int (usado para setter).
     *
     * @param precio Precio a validar (int).
     * @return Devuelve el precio como int.
     * @throws NumeroInvalidoException Si el precio es menor a 0.
     */
    public static int validarPrecio(int precio) throws NumeroInvalidoException {
        if (precio < 0) {
            throw NumeroInvalidoException.precioInvalido();
        }
        return precio;
    }

    /**
     * Valida que las paradas recibidas como int no sean un número negativo.
     *
     * @param paradasInt Paradas a validar (int).
     * @return Devuelve las paradas como int.
     * @throws NumeroInvalidoException Si es menor a 0.
     */
    public static int validarNumParadas(int paradasInt) throws NumeroInvalidoException {
        if (paradasInt < 0) {
            throw NumeroInvalidoException.numParadaInvalida();
        }
        return paradasInt;
    }
}
