# Delivery Service

Descrição
- Serviço Spring Boot para gerenciar fluxo de deliveries (criação, histórico e outbox).
- Implementação baseada em Java, Spring Boot, Spring Data JPA e Kafka (outbox pattern presente).

Tecnologias
- Java 17+\
- Maven 3.8+\
- Spring Boot 3+\
- Spring Data JPA
- Docker (para facilitar setup local)
- Kafka (producer/consumer)
- Banco de dados configurável (ex.: PostgreSQL)
  Arquitetura
- Padrão MVC (Model-View-Controller):
    - Model: entidades JPA (Delivery, HistoryOrder, DeliveryOutbox) representam o estado e persistência.
    - Controller: endpoints REST expõem operações (criar delivery, consultar por orderId, histórico).
    - Service/Component: lógica de negócio e orquestração (DeliveryFlowComponentImpl, ProcessOrderService).
- Outbox pattern: eventos persistidos em tabela de outbox (DeliveryOutbox) para garantir entrega eventual via Kafka.
- Consumidores Kafka para processamento assíncrono e reprocessamento controlado (ack/nack).

Requisitos para rodar localmente
1. Java 17 ou superior instalado
2. Maven 3.8 ou superior
3. Banco de dados (ex: PostgreSQL)
4. Kafka — necessário para produzir/consumir eventos
5. Docker
6. Postman

Configuração
- Editar "src/main/resources/application.properties" ou "application.yml":
  (para esses pontos pode utilizar a configuração padrão do projeto)
    - Configurar datasource (URL, username, password)
    - Configurar propriedades Kafka: `spring.kafka.bootstrap-servers`, topics, group id

Como rodar localmente (opções)
1. Rodar o arquivo docker-compose.yml
    - executar: "docker-compose up" no diretório do arquivo
      (responsável por criar instância do Kafka e do Postgres)
2. Usando IntelliJ IDEA
    - Abrir o projeto em IntelliJ IDEA 2025.3
    - Atualizar configurações de execução (profiles, variáveis de ambiente) conforme "application.properties"
    - Rodar os comandos "clean" "install" do maven
    - Run \(ou Debug\) da classe principal Spring Boot.
3. No Postman
    - Importar coleção Postman disponível em "BTG.postman_collection.json"
    - Testar endpoints REST (criar delivery, consultar por orderId, histórico por orderId)

Resumo
- Projeto Java Spring Boot com arquitetura MVC e outbox pattern para integração resiliente com Kafka.
- Requisitos principais: Java, Maven, DB e Kafka.  
