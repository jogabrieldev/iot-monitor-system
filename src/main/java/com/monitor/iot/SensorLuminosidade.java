package com.monitor.iot;

public class SensorLuminosidade extends DispositivoIoT {
	private int nivelLuz;

    public SensorLuminosidade(String id) {
        super(id);
    }

    public boolean estaEscuro() {
        return nivelLuz < 300; // Exemplo: abaixo de 300 lumens é considerado escuro
    }

    @Override
    public void lerDados() {
        // Simula escala de 0 a 1000
        this.nivelLuz = (int) (Math.random() * 1000);
        String estado = estaEscuro() ? "Escuro" : "Claro";
        System.out.println("[Lumi] ID: " + id + " | Nível: " + nivelLuz + " (" + estado + ")");
    }
	

}
