# A2DO-3D

A2DO-3D est une application JavaFX pour importer, visualiser, modifier et exporter des modèles 3D au format OBJ.

## Prérequis

- JDK 17 ou version ultérieure
- Maven
- Docker avec Docker Compose
- Un client VNC, par exemple RealVNC Viewer

## Lancer l’application

Depuis la racine du dépôt, compilez le projet Maven puis démarrez les services Docker. L’image de l’application utilise le JAR produit par Maven.

```bash
cd modellingAppF55
mvn -f projet/pom.xml clean package
docker compose up --build -d
```

Connectez le client VNC à `127.0.0.1` sur le port `5900` pour ouvrir l’interface. Depuis le même dossier, lancez `docker compose down` pour arrêter les services.

## Structure du dépôt

- [Application JavaFX](modellingAppF55/projet)
- [Initialisation de la base de données](modellingAppF55/db)
- [Configuration Docker Compose](modellingAppF55/docker-compose.yml)
