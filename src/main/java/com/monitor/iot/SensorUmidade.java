package com.monitor.iot;

public class SensorUmidade extends DispositivoIoT {
	private double umidadeRelativa;

    public SensorUmidade(String id) {
        super(id);
    }

    public int obterPorcentagem() {
        return (int) this.umidadeRelativa;
    }

    @Override
    public void lerDados() {
        this.umidadeRelativa = 30 + (Math.random() * 60);
        System.out.println("[Umid] ID: " + id + " | Valor: " + (int)umidadeRelativa + "%");
        if (this.umidadeRelativa < 20.0) {
            System.out.println(" --> [ALERTA: Ar muito seco! Ligue o umidificador]");
        } else {
            System.out.println(" (Normal)");
        }
    }
	

}
