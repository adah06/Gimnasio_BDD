/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.beans.instalaciones;

import java.sql.Time;

/**
 *
 * @author hilce
 */
public class DisponibilidadEquipo {
    private int idDispEquipo;
    private int idSucursal;
    private int numInventario;
    private String diaSemana;
    private Time horaInicio;
    private Time horaFin;
    private int cantidadTotal;
    private int cantidadOcupada;
    private String nombreSucursal;

    public DisponibilidadEquipo() {
    }

    public DisponibilidadEquipo(int idDispEquipo, int idSucursal,
             int numInventario, String diaSemana, Time horaInicio, Time horaFin,
             int cantidadTotal, int cantidadOcupada) {
        this.idDispEquipo = idDispEquipo;
        this.idSucursal = idSucursal;
        this.numInventario = numInventario;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.cantidadTotal = cantidadTotal;
        this.cantidadOcupada = cantidadOcupada;
    }

    public int getIdDispEquipo() {
        return idDispEquipo;
    }

    public void setIdDispEquipo(int idDispEquipo) {
        this.idDispEquipo = idDispEquipo;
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

    public String getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(String diaSemana) {
        this.diaSemana = diaSemana;
    }

    public Time getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(Time horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Time getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(Time horaFin) {
        this.horaFin = horaFin;
    }

    public int getCantidadTotal() {
        return cantidadTotal;
    }

    public void setCantidadTotal(int cantidadTotal) {
        this.cantidadTotal = cantidadTotal;
    }

    public int getCantidadOcupada() {
        return cantidadOcupada;
    }

    public void setCantidadOcupada(int cantidadOcupada) {
        this.cantidadOcupada = cantidadOcupada;
    }

    public String getNombreSucursal() {
        return nombreSucursal;
    }

    public void setNombreSucursal(String nombreSucursal) {
        this.nombreSucursal = nombreSucursal;
    } 
}
