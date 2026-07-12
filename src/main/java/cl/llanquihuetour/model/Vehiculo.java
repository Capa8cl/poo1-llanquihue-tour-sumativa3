package cl.llanquihuetour.model;

import cl.llanquihuetour.util.TextoVacioException;
import cl.llanquihuetour.util.ValidadorTextos;

/**
 *
 * Clase de ejemplo que muestra otro uso de la interfaz Registrable.
 */
public class Vehiculo implements Registrable {

    private String patente;
    private String modelo;
    private String marca;
    private String tipo;

    /**
     *
     * Constructor del vehículo de LlanquihueTour.
     *
     * @param patente Patente del vehículo.
     * @param modelo  Modelo del vehículo.
     * @param marca   Marca del vehículo.
     * @param tipo    Tipo de vehículo (van, sedán, minubus).
     * @throws TextoVacioException Si alguno de los campos de texto obligatorios viene vacío o null.
     */
    public Vehiculo(String patente, String modelo, String marca, String tipo) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(patente, "La patente");
        ValidadorTextos.validarNoVacio(modelo, "El modelo");
        ValidadorTextos.validarNoVacio(marca, "La marca");
        ValidadorTextos.validarNoVacio(tipo, "El tipo");

        this.patente = patente;
        this.modelo = modelo;
        this.marca = marca;
        this.tipo = tipo;
    }

    /**
     *
     * Muestra el resumen del vehículo.
     *
     * @return Resumen.
     */
    @Override
    public String mostrarResumen() {
        return "Patente: " + getPatente() + ". Modelo: " + getModelo() + ". Marca: " + getMarca() + ". Tipo: " + getTipo();
    }


    // Getters y Setters

    /**
     *
     * Obtiene la patente del vehículo.
     *
     * @return Patente del vehículo.
     */
    public String getPatente() {
        return patente;
    }

    /**
     *
     * Establece la patente del vehículo.
     *
     * @param patente Establece la patente del vehículo.
     * @throws TextoVacioException Si el texto está vacío.
     */
    public void setPatente(String patente) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(patente, "La patente");
        this.patente = patente;
    }

    /**
     *
     * Obtiene el modelo del vehículo.
     *
     * @return Modelo.
     */
    public String getModelo() {
        return modelo;
    }

    /**
     *
     * Establece el modelo del vehículo.
     *
     * @param modelo Establece el modelo.
     * @throws TextoVacioException Si el texto está vacío.
     */
    public void setModelo(String modelo) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(modelo, "El modelo");
        this.modelo = modelo;
    }

    /**
     *
     * Obtiene la marca del vehículo.
     *
     * @return Marca.
     */
    public String getMarca() {
        return marca;
    }

    /**
     *
     * Establece la marca del vehículo.
     *
     * @param marca Establece la marca.
     * @throws TextoVacioException Si el texto está vacío.
     */
    public void setMarca(String marca) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(marca, "La marca");
        this.marca = marca;
    }

    /**
     *
     * Obtiene el tipo de vehículo (van, sedán, minubus).
     *
     * @return Tipo.
     */
    public String getTipo() {
        return tipo;
    }

    /**
     *
     * Establece el tipo de vehículo.
     *
     * @param tipo Establece el tipo.
     * @throws TextoVacioException Si el texto está vacío.
     */
    public void setTipo(String tipo) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(tipo, "El tipo");
        this.tipo = tipo;
    }

    /**
     * Devuelve una representación en texto de la clase con todos sus atributos.
     *
     * @return Cadena de texto con la información detallada del objeto.
     */
    @Override
    public String toString() {
        return "Patente: " + patente + ", Modelo: " + modelo + ", Marca: " + marca + ", Tipo: " + tipo;
    }
}
