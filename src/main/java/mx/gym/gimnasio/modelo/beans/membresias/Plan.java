/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.beans.membresias;

/**
 *
 * @author hilce
 */
public class Plan {
    private int idPlan;
    private Integer idPlanBase;
    private String nombre;
    private String nombrePlanBase; //Auxiliar
    private int duracionDias;
    private double precio;

    public Plan() {
    }

    public Plan(int idPlan, String nombre, int duracionDias, double precio) {
        this.idPlan = idPlan;
        this.nombre = nombre;
        this.duracionDias = duracionDias;
        this.precio = precio;
    }

    public int getIdPlan() {
        return idPlan;
    }

    public void setIdPlan(int idPlan) {
        this.idPlan = idPlan;
    }

    public Integer getIdPlanBase() {
        return idPlanBase;
    }

    public void setIdPlanBase(Integer idPlanBase) {
        this.idPlanBase = idPlanBase;
    }
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombrePlanBase() {
        return nombrePlanBase;
    }

    public void setNombrePlanBase(String nombrePlanBase) {
        this.nombrePlanBase = nombrePlanBase;
    }

    public int getDuracionDias() {
        return duracionDias;
    }

    public void setDuracionDias(int duracionDias) {
        this.duracionDias = duracionDias;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    @Override
    public String toString() {
        return nombre + " ($" + precio + ")";
    }
    
}
