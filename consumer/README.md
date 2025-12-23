# Consumer - Cluster Mensageria

Este projeto é um dos componentes do trabalho prático proposto para simular o problema clássico do Produtor-Consumidor com uso de mensageria.

## 🧠 Contexto

A proposta do trabalho consiste em criar uma simulação com múltiplos serviços independentes que interagem entre si via RabbitMQ. O sistema possui dois tipos de itens que são produzidos por produtores, e consumidores com necessidades aleatórias consomem esses itens, desde que correspondam ao tipo desejado.

## ⚙️ Funcionamento

Este serviço representa o **consumidor**, responsável por:

- Ouvir continuamente a fila `produtos` do RabbitMQ.
- Avaliar se o item recebido corresponde ao tipo desejado (aleatório entre `Tipo_A` e `Tipo_B`).
- Ignorar mensagens que não sejam do tipo desejado.
- Caso o item seja do tipo esperado, consumir a mensagem, aguardando o tempo de consumo correspondente (7s para `Tipo_A` e 10s para `Tipo_B`).
- Registrar o processo completo no console.

Cada instância do consumidor é identificada por uma variável de ambiente `CONSUMER_ID`, permitindo múltiplas execuções simultâneas.

## 🛠 Tecnologias Utilizadas

- Java (puro)
- Maven
- RabbitMQ (via cliente AMQP)
