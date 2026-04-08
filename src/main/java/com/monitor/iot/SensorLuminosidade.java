package com.monitor.iot;

public class SensorLuminosidade extends DispositivoIoT {
	private int nivelLuz;

    public SensorLuminosidade(String id) {
        super(id);
    }

    public boolean estaEscuro() {
        return nivelLuz < 300;
    }

    @Override
    public void lerDados() {
   
        this.nivelLuz = (int) (Math.random() * 1000);
        String estado = estaEscuro() ? "Escuro" : "Claro";
        System.out.println("[Lumi] ID: " + id + " | Nível: " + nivelLuz + " (" + estado + ")");
    }
	

}
