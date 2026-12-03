/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.beans.instalaciones;

import java.sql.Date;

/**
 *
 * @author hilce
 */
public class Maquina {
    private int idSucursal;
    private int numInventario;
    private String tipo;
    private String marca;
    private Date fechaAdquisicion;
    private String estado; // operativo, mantenimiento, fuera
    private Date fechaUltimoMantenimiento;
    private String nombreSucursal; // Auxiliar

    public Maquina() {
    }

    public Maquina(int idSucursal, int numInventario, String tipo, String marca,
            Date fechaAdquisicion, String estado, 
            Date fechaUltimoMantenimiento) {
        this.idSucursal = idSucursal;
        this.numInventario = numInventario;
        this.tipo = tipo;
        this.marca = marca;
        this.fechaAdquisicion = fechaAdquisicion;
        this.estado = estado;
        this.fechaUltimoMantenimiento = fechaUltimoMantenimiento;
    }

    public int getIdSucursal() {
        return idSucursal;
    }

    public void setIdSucursal(int idSucursal) {
        this.idSucursal = idSucursal;
    }

    public int getNumInventario() {
        return numInventario;
    }

    public void setNumInventario(int numInventario) {
        this.numInventario = numInventario;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Date getFechaAdquisicion() {
        return fechaAdquisicion;
    }

    public void setFechaAdquisicion(Date fechaAdquisicion) {
        this.fechaAdquisicion = fechaAdquisicion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Date getFechaUltimoMantenimiento() {
        return fechaUltimoMantenimiento;
    }

    public void setFechaUltimoMantenimiento(Date fechaUltimoMantenimiento) {
        this.fechaUltimoMantenimiento = fechaUltimoMantenimiento;
    }

    public String getNombreSucursal() {
        return nombreSucursal;
    }

    public void setNombreSucursal(String nombreSucursal) {
        this.nombreSucursal = nombreSucursal;
    }
    
}
