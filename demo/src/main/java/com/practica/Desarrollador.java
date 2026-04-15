package com.practica;

public class Desarrollador extends Empleado{
    private int horasExtra;
    private double tarifaHoraExtra;

    public Desarrollador(String nombre, double salarioBase, int horasExtra, double tarifaHoraExtra){
        super(nombre, salarioBase);
        this.horasExtra = horasExtra;
        this.tarifaHoraExtra = tarifaHoraExtra;
    }
    
    @Override
    public double calcularSalario(){ 
        return salarioBase + (horasExtra * tarifaHoraExtra);
    }
}
