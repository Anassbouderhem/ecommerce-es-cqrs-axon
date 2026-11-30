# E-commerce : Event Sourcing + CQRS (Axon)

Système distribué de gestion de commandes basé sur des micro-services et une architecture pilotée par les événements.

## Stack
Spring Boot, Spring Cloud, Axon Framework, Axon Server, MySQL, Kafka, Angular

## Lancer l'infrastructure
docker compose up -d

- Axon Server : http://localhost:8024
- phpMyAdmin : http://localhost:8088
# Infrastructure Docker


## Axon Server (http://localhost:8024)
![Axon Server dashboard](screenshots/img.png)

## phpMyAdmin (http://localhost:8088)
![phpMyAdmin bases de données](screenshots/img_1.png)

# Customer-Service : Command side

## Flux
POST -> CustomerCommandController -> CommandGateway -> CustomerAggregate
-> CustomerCreatedEvent -> Axon Server (event store)

| Commande | Événement | Endpoint |
|---|---|---|
| CreateCustomerCommand | CustomerCreatedEvent | POST /commands/customers/create |
| UpdateCustomerCommand | CustomerUpdatedEvent | PUT /commands/customers/update/{id} |
| DeleteCustomerCommand | CustomerDeletedEvent | DELETE /commands/customers/delete/{id} |

## Captures
![Events dans Axon](screenshots/img_2.png)
![Test Swagger](screenshots/img_3.png)
![Test ](screenshots/img_4.png)![Test ](screenshots/img_5.png)
![Test ](screenshots/img_6.png)![Test ](screenshots/img_7.png)
![Test ](screenshots/img_8.png)

# Customer-Service : Query side

## Flux
CustomerCreatedEvent -> CustomerEventHandler (@EventHandler) -> MySQL (table customer)
GET /query/customers/all -> QueryGateway -> @QueryHandler -> CustomerRepository

| Endpoint | Rôle |
|---|---|
| GET /query/customers/all | Liste des clients |
| GET /query/customers/byId/{id} | Un client |

## Captures
![Test](screenshots/img_9.png)
![Table customer](screenshots/img_10.png)

# Inventory-Service : Category 

## Flux
POST -> CategoryCommandController -> CommandGateway -> CategoryAggregate
-> CategoryCreatedEvent -> Axon Server (event store)

CategoryCreatedEvent -> CategoryEventHandler (@EventHandler) -> MySQL (table category)
GET /query/categories -> QueryGateway -> @QueryHandler -> CategoryRepository

| Commande | Événement | Endpoint |
|---|---|---|
| CreateCategoryCommand | CategoryCreatedEvent | POST /commands/categories/create |
| UpdateCategoryCommand | CategoryUpdatedEvent | PUT /commands/categories/update/{id} |
| DeleteCategoryCommand | CategoryDeletedEvent | DELETE /commands/categories/delete/{id} |

| Endpoint | Rôle |
|---|---|
| GET /query/categories | Liste des catégories |


## Captures
![Events catégorie dans Axon](screenshots/img_13.png)
![Création d'une catégorie](screenshots/img_11.png)
![GET categories](screenshots/img_12.png)
![Table category](screenshots/img_14.png)