# Producer - Cluster Mensageria

Este projeto é um dos componentes do trabalho prático proposto para simular o problema clássico do Produtor-Consumidor com uso de mensageria.

## 🧠 Contexto

O trabalho propõe a implementação de um sistema composto por dois produtores e quatro consumidores, que se comunicam através de um serviço de mensageria (RabbitMQ). Cada produtor deve gerar itens aleatórios de dois tipos diferentes: `Tipo_A` e `Tipo_B`, cada um com seu tempo específico de produção.

## 🚧 Funcionamento

Este serviço representa o **produtor**, responsável por:

- Produzir itens aleatórios do tipo `Tipo_A` ou `Tipo_B`.
- Aguardar o tempo de produção correspondente (3,5s para `Tipo_A` e 5s para `Tipo_B`).
- Publicar a mensagem na fila do RabbitMQ (`produtos`).
- Registrar no console o processo de produção.

Cada instância do produtor identifica-se através de uma variável de ambiente `PRODUCER_ID`, permitindo que múltiplos produtores sejam executados de forma paralela e isolada.

## 🛠 Tecnologias Utilizadas

- Java (puro)
- Maven
- RabbitMQ (via cliente AMQP)
