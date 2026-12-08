/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author jayro
 */
public class Laptop extends EquipoReparacion {
    private boolean esGamer;
    private boolean requiereRepuestoImportado;

    public Laptop(String nombreCliente, String fallaReportada, String urgencia, 
                  int horasManoObra, boolean respaldoDatos, boolean limpiezaInterna,
                  boolean esGamer, boolean requiereRepuestoImportado) {
        super(nombreCliente, fallaReportada, urgencia, horasManoObra, respaldoDatos, limpiezaInterna);
        setEsGamer(esGamer);
        setRequiereRepuestoImportado(requiereRepuestoImportado);
    }

    public boolean isEsGamer() {
        return esGamer;
    }

    public final void setEsGamer(boolean esGamer) {
        this.esGamer = esGamer;
    }

    public boolean isRequiereRepuestoImportado() {
        return requiereRepuestoImportado;
    }

    public final void setRequiereRepuestoImportado(boolean requiereRepuestoImportado) {
        this.requiereRepuestoImportado = requiereRepuestoImportado;
    }

    @Override
    public double calcularPresupuesto() {
        double tarifaHora = esGamer ? 500.00 : 350.00;
        double subtotal = getHorasManoObra() * tarifaHora;
        if (requiereRepuestoImportado) {
            subtotal += 1200.00;
        }
        return aplicarExtrasYUrgencia(subtotal);
    }

    @Override
    public String getEspecificacionTecnica() {
        return (esGamer ? "Gamer" : "Estándar") + (requiereRepuestoImportado ? " | Rep. Importado" : "");
    }

    @Override
    public String getTipoEquipo() {
        return "Laptop";
    }
}