# 🏠 IoT Monitor System - Monitoramento Residencial

Este é um projeto de monitoramento residencial baseado em **IoT (Internet of Things)**, desenvolvido para fins acadêmicos. O sistema integra um software desenvolvido em **Java** que se comunica com sensores (simulados ou via Arduino) para monitorar variáveis ambientais em tempo real.

## 🚀 Tecnologias Utilizadas

* **Java 8+**: Linguagem base para a lógica de monitoramento.
* **Programação Orientada a Objetos (POO)**: Uso de conceitos avançados para escalabilidade.
* **Comunicação Serial**: Estrutura preparada para conexão via portas COM (ex: Arduino via USB).

## 🏗️ Diferenciais Técnicos (POO)

O projeto foi construído focando em boas práticas de desenvolvimento:

* **Abstração**: Uso da classe abstrata `DispositivoIoT` que define o comportamento padrão de qualquer sensor.
* **Polimorfismo**: O `GerenciadorResidencial` lida com uma lista de dispositivos genéricos, permitindo a execução de `lerDados()` independente do tipo de sensor.
* **Escalabilidade**: É fácil adicionar novos sensores (como fumaça ou presença) apenas estendendo a classe base.

## 📊 Sensores e Regras de Negócio

| Sensor | Medição | Alertas e Lógica |
| :--- | :--- | :--- |
| **Temperatura** | Celsius (°C) | Alerta de **Superaquecimento** acima de 35°C. |
| **Umidade** | Porcentagem (%) | Alerta de **Ar Seco** para valores abaixo de 20%. |
| **Luminosidade** | Lumens | Classificação inteligente entre **Claro** e **Escuro**. |

## 🛠️ Como Executar

1.  Certifique-se de ter o **JDK 8** ou superior instalado.
2.  Clone este repositório:
    ```bash
    git clone [https://github.com/jogabrieldev/iot-monitor-system.git](https://github.com/jogabrieldev/iot-monitor-system.git)
    ```
3.  Abra o projeto em sua IDE (Eclipse, IntelliJ ou VS Code).
4.  Execute a classe `GerenciadorResidencial.java`.

## 📁 Estrutura do Projeto

```text
src/main/java/com/monitor/iot/
├── DispositivoIoT.java       # Classe Abstrata (Base)
├── GerenciadorResidencial.java # Classe Principal e Lógica de Conexão
├── SensorTemperatura.java    # Implementação de Temperatura
├── SensorUmidade.java       # Implementação de Umidade
└── SensorLuminosidade.java  # Implementação de Luminosidade

📝 Exemplo de Saída (Console)
--- Conectando ao Arduino na porta: COM3 ---
--- Conexão estabelecida com sucesso! ---
--- Iniciando Monitoramento IoT ---
[Temp] ID: TEMP-01 | Valor: 28.40°C (Normal)
[Umid] ID: UMID-01 | Valor: 18% --> [ALERTA: Ar muito seco!]
[Lumi] ID: LUMI-01 | Nível: 850 (Claro)
-------------------------------------------