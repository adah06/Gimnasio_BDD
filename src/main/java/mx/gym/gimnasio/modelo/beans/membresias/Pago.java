/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.beans.membresias;

import java.sql.Date;

/**
 *
 * @author hilce
 */
public class Pago {
    private int idPago;
    private int idSocio;
    private int idMembresia;
    private int idEmpresa;
    private Date fechaPago;
    private double monto;
    private String metodoPago;
    private String periodoCubierto;
    private String nombreEmpresa; //Auxiliar
    private String nombreSocio;   // Auxiliar

    public Pago() {
    }

    public Pago(int idPago, int idSocio, int idMembresia,
            Date fechaPago, double monto, String metodoPago,
            String periodoCubierto) {
        this.idPago = idPago;
        this.idSocio = idSocio;
        this.idMembresia = idMembresia;
        this.fechaPago = fechaPago;
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.periodoCubierto = periodoCubierto;
    }

    public int getIdPago() {
        return idPago;
    }

    public void setIdPago(int idPago) {
        this.idPago = idPago;
    }

    public int getIdSocio() {
        return idSocio;
    }

    public void setIdSocio(int idSocio) {
        this.idSocio = idSocio;
    }

    public int getIdMembresia() {
        return idMembresia;
    }

    public void setIdMembresia(int idMembresia) {
        this.idMembresia = idMembresia;
    }

    public int getIdEmpresa() {
        return idEmpresa;
    }

    public void setIdEmpresa(int idEmpresa) {
        this.idEmpresa = idEmpresa;
    }
    
    public Date getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(Date fechaPago) {
        this.fechaPago = fechaPago;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getPeriodoCubierto() {
        return periodoCubierto;
    }

    public void setPeriodoCubierto(String periodoCubierto) {
        this.periodoCubierto = periodoCubierto;
    }

    public String getNombreSocio() {
        return nombreSocio;
    }

    public void setNombreSocio(String nombreSocio) {
        this.nombreSocio = nombreSocio;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }
    
}
