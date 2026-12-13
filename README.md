# TD7 - SOA

## Objectifs

- Faire évoluer des services en microservices
- Implémener et déployer des microservices en utilisant SpringBoot


## Ennoncé

On considère une application d'e-commerce. Pour cet exercices, on se focalise sur deux services : OrderService et InventoryService. Ces deux microservices utilisent une bases de données centralisée. Voici la liste des fonctionalités offertes par chaque service : 

1. OrderService :
    - Gérer les clients (enregistrement, suppression, mise à jour)
    - Gérer les commandes (création, mise à jour, suppression)
    - Vérification du stock 

2. InventoryService :
    - Vérification du stock
    - Gestion du stock (ajout d'articles, suppressions, mise à jour)
    - Vérification des commandes en attentes d'approvisionnement


## Missions

- Faites évoluer ces deux services en une archirecture microservices : définissez les microservices, ce que chaque microservice fait (i.e., les fonctionnalités) et la(les) BDD(s)      

- L'architecture doit être complète, incluant un service de découverte, de configuration ...etc

- Implémenter l'architecture que vous avez conçue 

## Modalités

Un compte rendu court décrivant l'architecture microservices que vous avez conçue et développée. 
Le lien github avec les codes sources sera nécessaires

Date de remise du compte rendu : 14/12/2026
 