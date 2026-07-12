package cl.llanquihuetour.util;

/**
 *
 * Clase auxiliar que contiene métodos de validación de texto para Llanquihue Tour.
 */
public class ValidadorTextos {

    /**
     *
     * Valida que el texto no esté vacío.
     *
     * @param texto Texto a validar.
     * @return Devuelve true si el texto está vacío o es null, devuelve false si tiene contenido.
     */
    public static boolean textoVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }

    /**
     *
     * Valida que el texto no esté vacío.
     *
     * @param texto       Texto a validar.
     * @param nombreCampo Nombre del campo para el mensaje de error.
     * @throws TextoVacioException Si el texto es null o está vacío.
     */
    public static void validarNoVacio(String texto, String nombreCampo) throws TextoVacioException {
        if (texto == null || texto.trim().isEmpty()) {
            throw TextoVacioException.vacio(nombreCampo);
        }
    }

}