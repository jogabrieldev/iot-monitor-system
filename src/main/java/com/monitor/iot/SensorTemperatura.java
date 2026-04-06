package com.monitor.iot;

public class SensorTemperatura extends DispositivoIoT {
	private double temperaturaAtual;

    public SensorTemperatura(String id) {
        super(id);
    }
    public double obterCelsius() {
        return this.temperaturaAtual;
    }
    @Override
    public void lerDados() {
        this.temperaturaAtual = 18 + (Math.random() * 17);
        System.out.println("[Temp] ID: " + id + " | Valor: " + String.format("%.2f", temperaturaAtual) + "°C");
        
        if (this.temperaturaAtual > 35.0) {
            System.out.println(" --> [ALERTA: Superaquecimento!]");
        } else {
            System.out.println(" (Normal)");
        }
    }



}
