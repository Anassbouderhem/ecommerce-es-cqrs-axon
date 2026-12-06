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


# Inventory-Service : Product et stock (Command + Query)

## Flux
POST -> ProductCommandController -> CommandGateway -> ProductAggregate
-> ProductCreatedEvent -> Axon Server (event store)

ProductCreatedEvent -> ProductEventHandler (@EventHandler) -> MySQL (table product)
GET /query/products -> QueryGateway -> @QueryHandler -> ProductRepository

## Modèle

Un produit est défini par son id, son nom, son prix, sa quantité en stock, son état et sa catégorie.

| État (enum `ProductStatus`) | Signification |
|---|---|
| AVAILABLE | Disponible |
| OUT_OF_STOCK | Rupture |
| IN_PRODUCTION | Production |
| DISCONTINUED | Abandon |

## Commandes et événements

| Commande | Événement | Endpoint |
|---|---|---|
| CreateProductCommand | ProductCreatedEvent | POST /commands/products/create |
| UpdateProductCommand | ProductUpdatedEvent | PUT /commands/products/update/{id} |
| ChangeProductStatusCommand | ProductStatusChangedEvent | PUT /commands/products/status/{id}?status= |
| AdjustStockCommand | StockAdjustedEvent | PUT /commands/products/stock/{id}?delta= |

| Endpoint Query | Rôle |
|---|---|
| GET /query/products | Liste des produits |
| GET /query/products/{id} | Un produit |

## Règles métier
- Nom obligatoire, prix strictement positif, catégorie obligatoire.
- Le stock ne peut jamais être négatif (« Stock insuffisant »).
- Stock à 0 : l'état passe automatiquement à Rupture.
- Retour du stock : l'état repasse à Disponible.

## Captures
![Création d'un produit](screenshots/img_15.png)
![GET produits](screenshots/img_16.png)
![Stock en rupture](screenshots/img_17.png)
![Erreur stock insuffisant](screenshots/img_18.png)
![Events produit dans Axon](screenshots/img_19.png)
![Table product](screenshots/img_20.png)