# 💬 Cluster Mensageria - Produtor/Consumidor com RabbitMQ

Este projeto foi desenvolvido como parte de um trabalho prático e tem como objetivo simular o clássico problema do **Produtor-Consumidor**, utilizando serviços independentes e comunicação assíncrona com **RabbitMQ**.

---

## 🧠 Sobre o Trabalho

O sistema implementa:

- **Dois produtores** que geram itens aleatórios de dois tipos: `Tipo_A` e `Tipo_B`.
- **Quatro consumidores** que desejam consumir aleatoriamente um dos dois tipos de item.
- Os itens possuem **tempos distintos de produção e consumo**, sendo:
  - Produção: `Tipo_A` leva 3,5 segundos e `Tipo_B` leva 5 segundos.
  - Consumo: o dobro do tempo de produção (7 segundos e 10 segundos, respectivamente).
- Cada produtor e consumidor é um **serviço Java independente**, que se comunica via **RabbitMQ**.

---

## 📦 Estrutura do Projeto

- `producer/`: Projeto Maven responsável por produzir mensagens com itens do tipo A ou B.  
  🔗 Mais detalhes no [`producer/README.md`](./producer/README.md)

- `consumer/`: Projeto Maven que consome mensagens da fila, apenas se forem do tipo desejado.  
  🔗 Mais detalhes no [`consumer/README.md`](./consumer/README.md)

- `docker-compose.yml`: Arquivo que orquestra os containers do RabbitMQ, produtores e consumidores.

---

## 🚀 Como Executar

### ✅ Pré-requisitos

- **Docker** instalado em sua máquina.

### ▶️ Execução

Para subir o sistema completo com RabbitMQ, 2 Producers e 4 Consumers:

```bash
docker-compose up --build
```

Esse comando irá:

1. **Construir** as imagens dos projetos Java (Producer e Consumer).
2. **Iniciar** um container RabbitMQ acessível via `localhost:15672` (login: `guest` / senha: `guest`).
3. **Executar** automaticamente:

   * 2 containers de Producer (com variáveis `PRODUCER_ID` distintas).
   * 4 containers de Consumer (com variáveis `CONSUMER_ID` distintas).

Você verá os logs dos produtores e consumidores diretamente no terminal.

### ⚠️ Observação Importante

Ao rodar o projeto com `docker-compose`, é normal ver mensagens de erro temporárias no console, como:

```
Tentativa 1 falhou. Aguardando RabbitMQ...
```

Isso acontece porque o serviço RabbitMQ pode levar alguns segundos para inicializar completamente. Os produtores e consumidores possuem uma lógica de **tentativas automáticas de reconexão**, então não é necessário se preocupar — eles continuarão tentando até que o RabbitMQ esteja pronto.

Além disso, o próprio container do RabbitMQ pode gerar **várias mensagens de log no console**, o que é esperado e indica que ele está configurando filas, conexões e permissões.

**Resumindo:**
Não se assuste com as mensagens iniciais de falha de conexão nem com o volume de logs do RabbitMQ — tudo isso faz parte do processo normal de inicialização do sistema.

---

## 📊 Monitoramento do RabbitMQ

A interface do RabbitMQ pode ser acessada pelo navegador:

```
URL: http://localhost:15672
Usuário: guest
Senha: guest
```

---

## 🛠 Tecnologias Utilizadas

* Java 21
* Maven
* RabbitMQ
* Docker
