package cl.llanquihuetour.model;


/**
 *
 * Contrato que indica que una clase "puede registrarse" en el sistema.
 */
public interface Registrable {

    /**
     *
     * Registra el objeto y devuelve un mensaje de confirmación.
     *
     * @return un mensaje que confirma que el registro se realizó.
     */
    public String mostrarResumen();

}
