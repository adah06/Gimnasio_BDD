/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.beans.instalaciones;

/**
 *
 * @author hilce
 */
public class SucursalCatalogo {
    private int idSucursal;
    private int idCatalogoPlanes;
    private String nombreSucursal;
    private String nombrePlan;

    public SucursalCatalogo() {
    }

    public SucursalCatalogo(int idSucursal, int idCatalogoPlanes) {
        this.idSucursal = idSucursal;
        this.idCatalogoPlanes = idCatalogoPlanes;
    }

    public int getIdSucursal() {
        return idSucursal;
    }

    public void setIdSucursal(int idSucursal) {
        this.idSucursal = idSucursal;
    }

    public int getIdCatalogoPlanes() {
        return idCatalogoPlanes;
    }

    public void setIdCatalogoPlanes(int idCatalogoPlanes) {
        this.idCatalogoPlanes = idCatalogoPlanes;
    }

    public String getNombreSucursal() {
        return nombreSucursal;
    }

    public void setNombreSucursal(String nombreSucursal) {
        this.nombreSucursal = nombreSucursal;
    }

    public String getNombrePlan() {
        return nombrePlan;
    }

    public void setNombrePlan(String nombrePlan) {
        this.nombrePlan = nombrePlan;
    }
    
}
