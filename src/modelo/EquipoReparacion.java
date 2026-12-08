/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author jayro
 */
public abstract class EquipoReparacion {
   private static int contadorOrdenes = 101;
    
    private final String codigoOrden;
    private String nombreCliente;
    private String fallaReportada;
    private String estado;
    private String urgencia;
    private int horasManoObra;
    private boolean respaldoDatos;
    private boolean limpiezaInterna;

    public EquipoReparacion(String nombreCliente, String fallaReportada, String urgencia, 
                            int horasManoObra, boolean respaldoDatos, boolean limpiezaInterna) {
        this.codigoOrden = "ORD-" + (contadorOrdenes++);
        this.estado = "RECIBIDO";
        setNombreCliente(nombreCliente);
        setFallaReportada(fallaReportada);
        setUrgencia(urgencia);
        setHorasManoObra(horasManoObra);
        setRespaldoDatos(respaldoDatos);
        setLimpiezaInterna(limpiezaInterna);
    }

    public String getCodigoOrden() {
        return codigoOrden;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public final void setNombreCliente(String nombreCliente) {
        if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacío.");
        }
        this.nombreCliente = nombreCliente.trim();
    }

    public String getFallaReportada() {
        return fallaReportada;
    }

    public final void setFallaReportada(String fallaReportada) {
        if (fallaReportada == null || fallaReportada.trim().length() < 5) {
            throw new IllegalArgumentException("La falla reportada debe tener al menos 5 caracteres.");
        }
        this.fallaReportada = fallaReportada.trim();
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (!estado.equals("RECIBIDO") && !estado.equals("EN_DIAGNOSTICO") && !estado.equals("LISTO_ENTREGA")) {
            throw new IllegalArgumentException("Estado de orden no válido.");
        }
        this.estado = estado;
    }

    public String getUrgencia() {
        return urgencia;
    }

    public final void setUrgencia(String urgencia) {
        if (urgencia == null || (!urgencia.equals("NORMAL") && !urgencia.equals("PRIORITARIO") && !urgencia.equals("GARANTIA"))) {
            throw new IllegalArgumentException("Nivel de urgencia inválido.");
        }
        this.urgencia = urgencia;
    }

    public int getHorasManoObra() {
        return horasManoObra;
    }

    public final void setHorasManoObra(int horasManoObra) {
        if (horasManoObra < 1 || horasManoObra > 40) {
            throw new IllegalArgumentException("Las horas de mano de obra deben estar entre 1 y 40.");
        }
        this.horasManoObra = horasManoObra;
    }

    public boolean isRespaldoDatos() {
        return respaldoDatos;
    }

    public final void setRespaldoDatos(boolean respaldoDatos) {
        this.respaldoDatos = respaldoDatos;
    }

    public boolean isLimpiezaInterna() {
        return limpiezaInterna;
    }

    public final void setLimpiezaInterna(boolean limpiezaInterna) {
        this.limpiezaInterna = limpiezaInterna;
    }

    protected double aplicarExtrasYUrgencia(double subtotalBase) {
        if (urgencia.equals("GARANTIA")) {
            return 0.00;
        }
        double total = subtotalBase;
        if (respaldoDatos) total += 200.00;
        if (limpiezaInterna) total += 150.00;
        
        if (urgencia.equals("PRIORITARIO")) {
            total *= 1.25;
        }
        return total;
    }

    public abstract double calcularPresupuesto();
    public abstract String getEspecificacionTecnica();
    public abstract String getTipoEquipo();
} 

