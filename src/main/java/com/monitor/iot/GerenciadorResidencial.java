package com.monitor.iot;

import java.util.ArrayList;
import java.util.List;

// import jssc.SerialPort; 

public class GerenciadorResidencial {

    private List<DispositivoIoT> listaSensores = new ArrayList<>();
    private String portaCOM = "COM3"; 

    public void adicionarSensor(DispositivoIoT s) {
        listaSensores.add(s);
    }

    public void iniciarMonitoramento() {
        System.out.println("--- Conectando ao Arduino na porta: " + portaCOM + " ---");
        
        boolean conectado = realizarConexaoSerial();
        
        if (conectado) {
            System.out.println("--- Conexão estabelecida com sucesso! ---");
            System.out.println("--- Iniciando Monitoramento IoT ---");
            try {
                while (true) {
                    for (DispositivoIoT sensor : listaSensores) {
                        sensor.lerDados();
                    }
                    System.out.println("-------------------------------------------");
                    Thread.sleep(3000);
                }
            } catch (InterruptedException e) {
                System.err.println("Monitoramento interrompido.");
            }
        } else {
            System.err.println("Erro: Não foi possível encontrar o Arduino.");
        }
    }

    private boolean realizarConexaoSerial() {
        return true; 
    }

    public static void main(String[] args) {
        GerenciadorResidencial gerenciador = new GerenciadorResidencial();

        gerenciador.adicionarSensor(new SensorTemperatura("TEMP-01"));
        gerenciador.adicionarSensor(new SensorUmidade("UMID-01"));
        gerenciador.adicionarSensor(new SensorLuminosidade("LUMI-01"));

        gerenciador.iniciarMonitoramento();
    }
}