package com.practica;

public class Main {
    public static void main(String[] args) {
        Gerente gere1 = new Gerente("Saul", 5000000.0, 500000.0);
        Desarrollador desa1 = new Desarrollador("Walter", 2500000.0, 16, 20000.0);

        gere1.mostrarInfo();
        desa1.mostrarInfo();
    }
}




