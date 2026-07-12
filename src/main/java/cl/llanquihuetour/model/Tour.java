package cl.llanquihuetour.model;


import cl.llanquihuetour.util.NumeroInvalidoException;
import cl.llanquihuetour.util.TextoVacioException;
import cl.llanquihuetour.util.ValidadorNumeros;
import cl.llanquihuetour.util.ValidadorTextos;

/**
 *
 * Representa al Tour de Llanquihue Tour.
 */
public class Tour {
    private String nombre;
    private String destino;
    private int precio;
    private GuiaTuristico guiaAsignado;

    /**
     *
     * Constructor del Tour
     *
     * @param nombre       Nombre del Tour
     * @param destino      Destino del Tour
     * @param precio       Precio de Tour
     * @param guiaAsignado Guía asignado al Tour.
     * @throws TextoVacioException     Si alguno de los campos de texto obligatorios viene vacío o null.
     * @throws NumeroInvalidoException Si el precio no pasa la validación.
     */
    public Tour(String nombre, String destino, int precio, GuiaTuristico guiaAsignado) throws TextoVacioException, NumeroInvalidoException {
        ValidadorTextos.validarNoVacio(nombre, "El nombre");
        ValidadorTextos.validarNoVacio(destino, "El destino");

        if (guiaAsignado == null) {
            throw new TextoVacioException("El guia asignado no puede estar vacío.");
        }

        this.nombre = nombre;
        this.destino = destino;
        this.precio = ValidadorNumeros.validarPrecio(precio);
        this.guiaAsignado = guiaAsignado;
    }

    /**
     *
     * Muestra la información del Tour.
     *
     * @return Información del Tour separado por salto de línea.
     */
    public String mostrarTour() {
        return toString();
    }

    // Getters y Setters

    /**
     *
     * Obtiene el nombre del Tour.
     *
     * @return Nombre del tour.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     *
     * Establece el nombre del Tour.
     *
     * @param nombre Establece el nombre del Tour.
     * @throws TextoVacioException Si el texto está vacío.
     */
    public void setNombre(String nombre) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(nombre, "El nombre");
        this.nombre = nombre;
    }

    /**
     *
     * Obtiene el destino del Tour.
     *
     * @return Destino del Tour.
     */
    public String getDestino() {
        return destino;
    }

    /**
     *
     * Establece el destino del Tour.
     *
     * @param destino Establece el destino del Tour.
     * @throws TextoVacioException Si está vacío.
     */
    public void setDestino(String destino) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(destino, "El destino");
        this.destino = destino;
    }

    /**
     *
     * Obtiene el precio del Tour.
     *
     * @return Precio del Tour.
     */
    public int getPrecio() {
        return precio;
    }

    /**
     *
     * Establece el precio del Tour.
     *
     * @param precio Establece el precio del Tour.
     * @throws NumeroInvalidoException Si el número no es válido.
     */
    public void setPrecio(int precio) throws NumeroInvalidoException {
        this.precio = ValidadorNumeros.validarPrecio(precio);
    }

    /**
     * Devuelve una representación en texto de la clase con todos sus atributos.
     *
     * @return Cadena de texto con la información detallada del objeto.
     */
    @Override
    public String toString() {
        return "Nombre Tour: " + nombre + ". Destino: " + destino + ". Precio: $" + precio + ". Guia Asignado: " + guiaAsignado.getNombre() + " " + guiaAsignado.getApellido();
    }
}
