# TP — Microservices Docker + Consul + Gateway

Trois applications Spring Boot Java 17 (3.4.5, Spring Cloud 2024.0.1) et trois services d'infrastructure.
Les services Client et Voiture disposent de leur propre base MySQL ; Client appelle Voiture par nom logique via Consul et RestTemplate. Gateway fait le routage avec Spring Cloud LoadBalancer.

## 1. Prérequis
- Docker Desktop démarré, Docker Compose v2.
- Vérifier : docker --version ; docker compose version.
- Ports libres : 3306, 8500, 8888, 8088, 8089, 8081.
- Arrêter uniquement les autres services occupant ces ports (XAMPP / anciens TP, etc.).

## 2. Construction et démarrage
Depuis le dossier racine qui contient docker-compose.yml :
    docker compose config
    docker build -t client-service:1.0 ./clientService
    docker compose up -d --build
    docker compose ps
    docker compose logs -f gateway-service

Les Dockerfiles multi-stage compilent le JAR dans le builder Maven puis le copient dans l'image Java runtime.
Dans Docker, localhost désigne le conteneur courant, mysql et consul désignent les services DNS du réseau Compose.

## 3. Résultats attendus (à vérifier après lancement)
- Consul UI : http://localhost:8500/ui/ — gateway, service-client, service-voiture ; attendre les checks passing (les services ont besoin de quelques secondes).
- phpMyAdmin : http://localhost:8081 — utilisateur root / mot de passe root (ou MYSQL_ROOT_PASSWORD dans .env).
  Bases : Micro_ClientDB et Micro_VoitureDB. Les tables sont créées par Hibernate.
- Gateway : http://localhost:8888/
- Client : http://localhost:8088/
- Voiture : http://localhost:8089/

## 4. Tester les API
GET http://localhost:8088/api/clients
GET http://localhost:8089/api/voitures
GET http://localhost:8888/api/clients
GET http://localhost:8888/api/voitures
GET http://localhost:8888/api/clients/1/voitures

La dernière requête passe par Gateway -> Client -> Voiture. Client résout service-voiture par Consul, sans URL IP fixe.
Au premier démarrage, deux clients et deux voitures d'exemple sont enregistrés si les tables sont vides. Sur une base existante, adapter l'identifiant selon les résultats réels.
Les chemins /SERVICE-CLIENT/clients et /SERVICE-VOITURE/voitures sont également pris en charge par Gateway.
Importer la collection Postman dans le dossier postman/.
Les API proposent GET, POST, PUT et DELETE. La propriété clientId est un identifiant logique (pas de clé étrangère entre deux bases de microservices).

Exemple de test PowerShell/curl :
    curl.exe http://localhost:8888/api/clients
    curl.exe http://localhost:8888/api/voitures
    curl.exe http://localhost:8888/api/clients/1/voitures
    curl.exe http://localhost:8500/v1/catalog/services

## 5. Mini défis et dépannage
    docker compose restart client-service
    docker compose logs -f client-service
    docker compose logs -f gateway-service
    docker compose ps

- Port déjà utilisé : vérifier docker ps et les processus locaux avant d'arrêter l'ancien service.
- MySQL indisponible : docker compose logs mysql. Les deux services JPA attendent le healthcheck MySQL.
- Consul vide : vérifier les logs, l'adresse consul:8500 et /actuator/health.
- Gateway 503 : attendre l'enregistrement healthy et vérifier les noms logiques dans Consul.
- Connexion phpMyAdmin : root/root par défaut ; host mysql. Les identifiants du volume initialisé ne changent pas automatiquement avec .env.
- Le compte root distant est autorisé pour ce TP local uniquement. Les ports hôtes sont attachés à 127.0.0.1. Ne pas déployer cette configuration en production.

## 6. Arrêter
    docker compose down

Le volume mysql_data préserve les données. docker compose down -v efface le volume de ce TP : ne l'utiliser que si les données sont jetables.

## 7. Captures à réaliser
Structure, Dockerfiles, docker build, docker compose ps, Consul UI et les 3 services passing, phpMyAdmin avec les deux bases, appels Gateway, logs après restart.
Aucune capture de conteneurs démarrés n'est incluse : le démarrage Docker doit être testé sur la machine du TP.
<img width="344" height="109" alt="image" src="https://github.com/user-attachments/assets/489946dc-7302-4753-a34e-d3dc16424fba" />
<img width="410" height="104" alt="image" src="https://github.com/user-attachments/assets/09fba125-66e1-4352-a4e3-c3c496161505" />
<img width="492" height="109" alt="image" src="https://github.com/user-attachments/assets/d716d79c-2c81-4806-9df6-ede0c0a97c9b" />
<img width="322" height="154" alt="image" src="https://github.com/user-attachments/assets/a231480d-2929-47dd-bb07-e492596a1798" />





