package cl.llanquihuetour.data;

import cl.llanquihuetour.model.ColaboradorExterno;
import cl.llanquihuetour.model.GuiaTuristico;
import cl.llanquihuetour.model.Registrable;
import cl.llanquihuetour.model.Vehiculo;

import java.util.ArrayList;

/**
 *
 * Clase encargada gestionar los registros de LlanquihueTour.
 */
public class GestorEntidades {
    private ArrayList<Registrable> listaRegistros;

    /**
     *
     * Constructor de la clase GestorEntidades.
     */
    public GestorEntidades() {
        this.listaRegistros = new ArrayList<>();
    }

    /**
     *
     * Agrega un objeto a la colección.
     *
     * @param registro Registro del objeto.
     */
    public void agregarRegistro(Registrable registro) {
        listaRegistros.add(registro);
    }

    /**
     *
     * Recorre todos los registros almacenados y los muestra en consola.
     */
    public void mostrarTodosLosRegistros() {
        if (listaRegistros.isEmpty()) {
            System.out.println("No hay registros.");
            return;
        }
        for (Registrable item : listaRegistros) {
            System.out.println(item.mostrarResumen());
        }
    }

    /**
     *
     * Obtiene un resumen de todos los registros para usar en la GUI.
     *
     * @return String con todos los registros unidos por un salto de línea.
     */
    public String obtenerResumenParaGUI() {
        if (listaRegistros.isEmpty()) {
            return "No existen registros guardados actualmente.";
        }

        StringBuilder sb = new StringBuilder();

        for (Registrable item : listaRegistros) {
            if (item instanceof GuiaTuristico) {
                sb.append("Guía Turístico | ");
            } else if (item instanceof Vehiculo) {
                sb.append("Vehículo | ");
            } else if (item instanceof ColaboradorExterno) {
                sb.append("Colaborador Externo | ");
            }

            sb.append(item.mostrarResumen()).append("\n");
        }
        return sb.toString();
    }

}
