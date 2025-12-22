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
3. Banco de dados (PostgreSQL)
4. Kafka — necessário para produzir/consumir eventos
5. Docker (https://docs.docker.com/desktop/setup/install/windows-install/)
6. Postman (https://www.postman.com/downloads/)

Como rodar localmente (opções)
1. Rodar o arquivo docker-compose.yml
    - Apos instalar o Docker Desktop, abrir terminal/cmd 
    - (é possivel rodar diretamente pelo IntelliJ IDEA também entrando no arquivo e clicando em run - funcionalidade os intelliJ mais recentes)
    - executar: "docker-compose up" no diretório do arquivo
      (responsável por criar instância do Kafka e do Postgres)
2. Usando IntelliJ IDEA
    - Abrir o projeto em IntelliJ IDEA 2025.3
    - Rodar os comandos "clean" "install" do maven
    - Run \(ou Debug\) da classe principal Spring Boot.
3. No Postman
    - Importar coleção Postman disponível em "BTG.postman_collection.json"
    - Testar endpoints REST (criar delivery, consultar por orderId, histórico por orderId)
    - Rodar primeiramente o POST para criar delivery (/create)
    - Consultar o status via GET (/delivery-flow) com o retorno do POST (deve ser via PathVariable)
Vale ressaltar que ao rodar a aplicação, sera criado os topicos do kafka automaticamente (KafkaTopicConfig)
Resumo
- Projeto Java Spring Boot com arquitetura MVC e outbox pattern para integração resiliente com Kafka.
- Requisitos principais: Java, Maven, DB e Kafka.  

Tecnologias utilizadas:
- Java: Linguagem de programação amplamente utilizada, com forte suporte para desenvolvimento backend.
    e facilidade de integração com diversas bibliotecas e framework além de maior conformo para implementação.
- Spring Boot 3+: Framework robusto para desenvolvimento rápido de aplicações web, abstraindo varios frameworks
    e facilitando a integração.
- Kafka: Plataforma de streaming distribuído para comunicação assíncrona e escalável, sendo das open source
    uma das mais rapidas, confiáveis e escaláveis .
- Docker: Facilita o setup de ambientes locais com containers.
- PostgreSQL: Banco de dados relacional que é justificado pela necessidade de consulta de historico,
    sendo mais recomendado para "Gets" 1 pra N e entre os open source um dos mais recomendados para uso de outbox.
- Maven: Ferramenta de build e gerenciamento de dependências Java

