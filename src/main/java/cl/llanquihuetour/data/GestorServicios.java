package cl.llanquihuetour.data;

import cl.llanquihuetour.model.ExcursionCultural;
import cl.llanquihuetour.model.PaseoLacustre;
import cl.llanquihuetour.model.RutaGastronomica;
import cl.llanquihuetour.model.ServicioTuristico;
import cl.llanquihuetour.util.NumeroInvalidoException;
import cl.llanquihuetour.util.TextoVacioException;

import java.util.ArrayList;

/**
 *
 * Crea las instancias de prueba para los Servicios Turísticos de Llanquihue Tour.
 */
public class GestorServicios {

    /**
     *
     * Instancias de Prueba.
     *
     * @return Lista de Servicios Turísticos.
     * @throws TextoVacioException     Si alguno de los campos de texto obligatorios viene vacío o null.
     * @throws NumeroInvalidoException Si el número es inválido o menor a cero.
     * @throws TextoVacioException     Si alguno de los campos de texto obligatorios viene vacío o null.
     * @throws NumeroInvalidoException Si el número es inválido o menor a cero.
     */
    public ArrayList<ServicioTuristico> generarServiciosTuristicos() throws TextoVacioException, NumeroInvalidoException {
        ArrayList<ServicioTuristico> serviciosTuristicos = new ArrayList<>();

        serviciosTuristicos.add(new ServicioTuristico("Senderismo", "4", "30"));
        serviciosTuristicos.add(new ExcursionCultural("Ruta de Colonos", "3", "30", "Frutillar Bajo"));
        serviciosTuristicos.add(new PaseoLacustre("Vuelta a la Isla", "2", "15", "Lancha a Motor"));
        serviciosTuristicos.add(new RutaGastronomica("Sabores Locales", "5", "30", 3));
        serviciosTuristicos.add(new RutaGastronomica("Tour de la Cerveza Artesanal", "2", "45", 3));

        return serviciosTuristicos;
    }
}
