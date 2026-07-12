package cl.llanquihuetour.model;

import cl.llanquihuetour.util.TextoVacioException;
import cl.llanquihuetour.util.ValidadorTextos;

/**
 *
 * Representa la dirección física de la persona.
 */
public class Direccion {
    private String calle;
    private String numero; // Se incluye como String por si existe dirección tipo "Calle 52B" o "Calle 24-C"
    private String ciudad;
    private String region;

    /**
     *
     * Constructor de la dirección completa de la persona.
     *
     * @param calle  Nombre de la calle.
     * @param numero Número de la calle.
     * @param ciudad Ciudad de la dirección.
     * @param region Región de la dirección.
     * @throws TextoVacioException Si alguno de los campos de texto obligatorios viene vacío o null.
     */
    public Direccion(String calle, String numero, String ciudad, String region) throws TextoVacioException {

        ValidadorTextos.validarNoVacio(calle, "La calle");
        ValidadorTextos.validarNoVacio(numero, "El número de la calle");
        ValidadorTextos.validarNoVacio(ciudad, "La ciudad");
        ValidadorTextos.validarNoVacio(region, "La región");

        this.calle = calle;
        this.numero = numero;
        this.ciudad = ciudad;
        this.region = region;
    }

    /**
     *
     * Muestra la dirección completa en una línea.
     *
     * @return Dirección completa en una línea.
     */
    public String mostrarDireccion() {
        return toString();
    }

    // Getters y Setters

    /**
     *
     * Obtiene la calle de la dirección.
     *
     * @return Nombre de la calle.
     */
    public String getCalle() {
        return calle;
    }

    /**
     *
     * Establece la calle de la dirección.
     *
     * @param calle Establece el nombre de la calle.
     * @throws TextoVacioException Si el texto está vacío.
     */
    public void setCalle(String calle) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(calle, "La calle");
        this.calle = calle;
    }

    /**
     *
     * Obtiene el número de la calle de la dirección.
     *
     * @return Número de la calle.
     */
    public String getNumero() {
        return numero;
    }

    /**
     *
     * Establece el número de la calle de la dirección.
     *
     * @param numero Establece el número de la calle.
     * @throws TextoVacioException Si el texto está vacío.
     */
    public void setNumero(String numero) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(numero, "El número de la calle");
        this.numero = numero;
    }

    /**
     *
     * Obtiene la ciudad de la dirección.
     *
     * @return Nombre de la ciudad.
     */
    public String getCiudad() {
        return ciudad;
    }

    /**
     *
     * Establece la ciudad de la dirección.
     *
     * @param ciudad Establece la ciudad.
     * @throws TextoVacioException Si el texto está vacío.
     */
    public void setCiudad(String ciudad) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(ciudad, "La ciudad");
        this.ciudad = ciudad;
    }

    /**
     *
     * Obtiene la región de la dirección.
     *
     * @return Nombre de la región.
     */
    public String getRegion() {
        return region;
    }

    /**
     *
     * Establece la región de la dirección.
     *
     * @param region Establece la región.
     * @throws TextoVacioException Si el texto está vacío.
     */
    public void setRegion(String region) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(region, "La región");
        this.region = region;
    }

    /**
     * Devuelve una representación en texto de la clase con todos sus atributos.
     *
     * @return Cadena de texto con la información detallada del objeto.
     */
    @Override
    public String toString() {
        return calle + ", N° " + numero + ", " + ciudad + ", " + region;
    }

}
