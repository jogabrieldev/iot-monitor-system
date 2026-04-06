package com.monitor.iot;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorResidencial {

	private List<DispositivoIoT> listaSensores = new ArrayList<>();

    public void adicionarSensor(DispositivoIoT s) {
        listaSensores.add(s);
    }

    public void iniciarMonitoramento() {
        System.out.println("--- Iniciando Monitoramento IoT ---");
        try {
            while (true) {
                for (DispositivoIoT sensor : listaSensores) {
                    sensor.lerDados();
                }
                System.out.println("-----------------------------------");
                Thread.sleep(3000); // Aguarda 3 segundos para a próxima leitura
            }
        } catch (InterruptedException e) {
            System.out.println("Monitoramento interrompido.");
        }
    }

    public static void main(String[] args) {
        GerenciadorResidencial gerenciador = new GerenciadorResidencial();

        // Instanciando os sensores conforme o plano
        gerenciador.adicionarSensor(new SensorTemperatura("TEMP-01"));
        gerenciador.adicionarSensor(new SensorUmidade("UMID-01"));
        gerenciador.adicionarSensor(new SensorLuminosidade("LUMI-01"));

        // Iniciando o loop de processamento
        gerenciador.iniciarMonitoramento();
    }

}
