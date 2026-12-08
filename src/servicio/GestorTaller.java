/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

/**
 *
 * @author jayro
 */
import java.util.ArrayList;
import modelo.EquipoReparacion;

public class GestorTaller {
    private ArrayList<EquipoReparacion> listaOrdenes;

    public GestorTaller() {
        this.listaOrdenes = new ArrayList<>();
    }

    public void registrarOrden(EquipoReparacion equipo) {
        if (equipo != null) {
            listaOrdenes.add(equipo);
        }
    }

    public ArrayList<EquipoReparacion> filtrarPorEstado(String filtro) {
        ArrayList<EquipoReparacion> filtradas = new ArrayList<>();
        for (EquipoReparacion eq : listaOrdenes) {
            if (filtro.equalsIgnoreCase("TODOS") || eq.getEstado().equalsIgnoreCase(filtro)) {
                filtradas.add(eq);
            }
        }
        return filtradas;
    }

    public boolean avanzarEstadoOrden(String codigoOrden) {
        for (EquipoReparacion eq : listaOrdenes) {
            if (eq.getCodigoOrden().equals(codigoOrden)) {
                switch (eq.getEstado()) {
                    case "RECIBIDO":
                        eq.setEstado("EN_DIAGNOSTICO");
                        return true;
                    case "EN_DIAGNOSTICO":
                        eq.setEstado("LISTO_ENTREGA");
                        return true;
                    case "LISTO_ENTREGA":
                        return false; 
                }
            }
        }
        return false;
    }

    public double calcularRecaudacionTotal() {
        double total = 0.0;
        for (EquipoReparacion eq : listaOrdenes) {
            total += eq.calcularPresupuesto();
        }
        return total;
    }
}