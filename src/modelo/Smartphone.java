/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author jayro
 */
public class Smartphone extends EquipoReparacion {
    private String sistemaOperativo;
    private boolean cambioPantalla;

    public Smartphone(String nombreCliente, String fallaReportada, String urgencia, 
                      int horasManoObra, boolean respaldoDatos, boolean limpiezaInterna,
                      String sistemaOperativo, boolean cambioPantalla) {
        super(nombreCliente, fallaReportada, urgencia, horasManoObra, respaldoDatos, limpiezaInterna);
        setSistemaOperativo(sistemaOperativo);
        setCambioPantalla(cambioPantalla);
    }

    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    public final void setSistemaOperativo(String sistemaOperativo) {
        if (sistemaOperativo == null || (!sistemaOperativo.equals("Android") && !sistemaOperativo.equals("iOS"))) {
            throw new IllegalArgumentException("Sistema operativo inválido (debe ser Android o iOS).");
        }
        this.sistemaOperativo = sistemaOperativo;
    }

    public boolean isCambioPantalla() {
        return cambioPantalla;
    }

    public final void setCambioPantalla(boolean cambioPantalla) {
        this.cambioPantalla = cambioPantalla;
    }

    @Override
    public double calcularPresupuesto() {
        double subtotal = getHorasManoObra() * 250.00;
        if (cambioPantalla) {
            subtotal += 1800.00;
        }
        return aplicarExtrasYUrgencia(subtotal);
    }

    @Override
    public String getEspecificacionTecnica() {
        return "SO: " + sistemaOperativo + (cambioPantalla ? " | Cambio Pantalla" : "");
    }

    @Override
    public String getTipoEquipo() {
        return "Smartphone";
    }
}