package cl.llanquihuetour.model;

import cl.llanquihuetour.util.TextoVacioException;
import cl.llanquihuetour.util.ValidadorTextos;

/**
 *
 * Representa a la Persona de Llanquihue Tour.
 */
public abstract class Persona implements Registrable {
    private String nombre;
    private String apellido;
    private Rut rut;
    private String telefono;
    private String correo;
    private Direccion direccion;

    /**
     *
     * Constructor de la persona de Llanquihue Tour.
     *
     * @param nombre    Nombre de la persona.
     * @param apellido  Apellido de la persona.
     * @param rut       RUT de la persona.
     * @param telefono  Teléfono de la persona.
     * @param direccion Dirección de la persona.
     * @param correo    Correo electrónico de la persona.
     * @throws TextoVacioException Si alguno de los campos de texto obligatorios viene vacío o null.
     */
    public Persona(String nombre, String apellido, Rut rut, String telefono, Direccion direccion, String correo) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(nombre, "El nombre");
        ValidadorTextos.validarNoVacio(apellido, "El apellido");
        ValidadorTextos.validarNoVacio(telefono, "El teléfono");
        ValidadorTextos.validarNoVacio(correo, "El correo");

        this.nombre = nombre;
        this.apellido = apellido;
        this.rut = rut;
        this.telefono = telefono;
        this.direccion = direccion;
        this.correo = correo;
    }

    /**
     *
     * Muestra el resumen del Colaborador Externo.
     *
     * @return Resumen.
     */
    @Override
    public String mostrarResumen() {
        return "Nombre: " + getNombre() + " " + getApellido() + ". RUT: " + getRut();
    }

    /**
     *
     * Muestra la información de la persona.
     *
     * @return Datos de la persona separados por salto de línea.
     */
    public String mostrarInformacion() {
        return toString();
    }

    // Setters y Getters

    /**
     *
     * Obtiene el nombre de la persona.
     *
     * @return Nombre de la persona.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     *
     * Establece el nombre de la persona.
     *
     * @param nombre Establece nombre.
     * @throws TextoVacioException Si el texto está vacío.
     */
    public void setNombre(String nombre) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(nombre, "El nombre");
        this.nombre = nombre;
    }

    /**
     *
     * Obtiene el apellido de la persona.
     *
     * @return Apellido de la persona.
     */
    public String getApellido() {
        return apellido;
    }

    /**
     *
     * Establece el apellido de la persona.
     *
     * @param apellido Establece apellido.
     * @throws TextoVacioException Si el texto está vacío.
     */
    public void setApellido(String apellido) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(apellido, "El apellido");
        this.apellido = apellido;
    }

    /**
     *
     * Obtiene el RUT de la persona.
     *
     * @return RUT de la persona.
     */
    public Rut getRut() {
        return rut;
    }

    /**
     *
     * Establece el RUT de la persona.
     *
     * @param rut Establece el RUT.
     * @throws TextoVacioException Si el texto está vacío o null.
     */
    public void setRut(Rut rut) throws TextoVacioException {
        if (rut == null) {
            throw TextoVacioException.vacio("El RUT");
        }
        this.rut = rut;
    }

    /**
     *
     * Obtiene el teléfono de la persona.
     *
     * @return Teléfono de la persona.
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     *
     * Establece el teléfono de la persona.
     *
     * @param telefono Establece teléfono.
     * @throws TextoVacioException Si el texto está vacío.
     */
    public void setTelefono(String telefono) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(telefono, "El teléfono");
        this.telefono = telefono;
    }

    /**
     *
     * Obtiene correo de la persona.
     *
     * @return Correo de la persona.
     */
    public String getCorreo() {
        return correo;
    }

    /**
     *
     * Establece correo de la persona.
     *
     * @param correo Establece correo.
     * @throws TextoVacioException Si el texto está vacío.
     */
    public void setCorreo(String correo) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(correo, "El correo");
        this.correo = correo;
    }

    /**
     *
     * Obtiene la dirección de la persona.
     *
     * @return Dirección de la persona.
     */
    public Direccion getDireccion() {
        return direccion;
    }

    /**
     *
     * Establece dirección de la persona.
     *
     * @param direccion Establece dirección.
     * @throws TextoVacioException Si el texto está vacío o es null.
     */
    public void setDireccion(Direccion direccion) throws TextoVacioException {
        if (direccion == null) {
            throw TextoVacioException.vacio("La dirección");
        }
        this.direccion = direccion;
    }

    /**
     * Devuelve una representación en texto de la clase con todos sus atributos.
     *
     * @return Cadena de texto con la información detallada del objeto.
     */
    @Override
    public String toString() {
        return "Nombre: " + nombre + " Apellido: " + apellido + ". RUT: " + rut + ". Telefono: " + telefono + ". Correo: " + correo + ". Dirección: " + direccion;
    }

}
