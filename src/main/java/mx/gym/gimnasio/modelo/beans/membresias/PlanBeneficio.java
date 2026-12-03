/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.beans.membresias;

/**
 *
 * @author hilce
 */
public class PlanBeneficio {
    private int idPlan;
    private int idBeneficio;
    private String nombrePlan; // Auxiliar 
    private String nombreBeneficio; //Auxiliar

    public PlanBeneficio() {
    }

    public PlanBeneficio(int idPlan, int idBeneficio) {
        this.idPlan = idPlan;
        this.idBeneficio = idBeneficio;
    }

    public int getIdPlan() {
        return idPlan;
    }

    public void setIdPlan(int idPlan) {
        this.idPlan = idPlan;
    }

    public int getIdBeneficio() {
        return idBeneficio;
    }

    public void setIdBeneficio(int idBeneficio) {
        this.idBeneficio = idBeneficio;
    }

    public String getNombrePlan() {
        return nombrePlan;
    }

    public void setNombrePlan(String nombrePlan) {
        this.nombrePlan = nombrePlan;
    }

    public String getNombreBeneficio() {
        return nombreBeneficio;
    }

    public void setNombreBeneficio(String nombreBeneficio) {
        this.nombreBeneficio = nombreBeneficio;
    }
    
}
