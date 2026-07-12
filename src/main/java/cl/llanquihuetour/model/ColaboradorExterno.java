package cl.llanquihuetour.model;

import cl.llanquihuetour.util.TextoVacioException;
import cl.llanquihuetour.util.ValidadorTextos;

public class ColaboradorExterno extends Persona implements Registrable {

    private String nombreEmpresa;
    private String tipoServicio;

    public ColaboradorExterno(String nombre, String apellido, Rut rut, String telefono, Direccion direccion, String correo, String nombreEmpresa, String tipoServicio) throws TextoVacioException {
        super(nombre, apellido, rut, telefono, direccion, correo);
        ValidadorTextos.validarNoVacio(nombreEmpresa, "El nombre de la empresa");
        ValidadorTextos.validarNoVacio(tipoServicio, "El tipo de servicio");

        this.nombreEmpresa = nombreEmpresa;
        this.tipoServicio = tipoServicio;
    }

    /**
     *
     * Muestra el resumen del Colaborador Externo.
     *
     * @return Resumen.
     */
    @Override
    public String mostrarResumen() {
        return "Nombre: " + getNombre() + " " + getApellido() + ". Empresa: " + getNombreEmpresa() + ". Servicio: " + getTipoServicio();
    }

    /**
     *
     * Muestra la información del Colaborador Externo.
     *
     * @return Datos del Colaborador Externo.
     */
    @Override
    public String mostrarInformacion() {
        return toString();
    }


    // Getters y Setters

    /**
     *
     * Obtiene el nombre de la empresa del Colaborador Externo.
     *
     * @return Nombre de la empresa.
     */
    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    /**
     *
     * Establece el nombre de la empresa del Colaborador Externo.
     *
     * @param nombreEmpresa Establece nombre de la empresa.
     * @throws TextoVacioException Si el texto está vacío.
     */
    public void setNombreEmpresa(String nombreEmpresa) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(nombreEmpresa, "El nombre de la empresa");
        this.nombreEmpresa = nombreEmpresa;
    }

    /**
     *
     * Obtiene el tipo de servicio del Colaborador Externo.
     *
     * @return Tipo de servicio
     */
    public String getTipoServicio() {
        return tipoServicio;
    }

    /**
     *
     * Establece tipo de servicio del Colaborador Externo.
     *
     * @param tipoServicio Establece tipo de servicio.
     * @throws TextoVacioException Si el texto está vacío.
     */
    public void setTipoServicio(String tipoServicio) throws TextoVacioException {
        ValidadorTextos.validarNoVacio(tipoServicio, "El tipo de servicio");
        this.tipoServicio = tipoServicio;
    }

    @Override
    public String toString() {
        return super.mostrarInformacion() + " Empresa " + getNombreEmpresa() + " Tipo de servicio: " + getTipoServicio();
    }

}
