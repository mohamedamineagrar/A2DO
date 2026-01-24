A2DO-3D app

L'objectif principal de l'application A2DO-3D, dédiée à la gestion et à la visualisation
de fichiers 3D, est de fournir aux utilisateurs un outil fiable et efficace pour importer,
modifier et exporter des fichiers 3D, tout en assurant une gestion fluide et intuitive des
fichiers dans des formats .obj.

Prérequis
Avant de commencer, assurez-vous d'avoir installé les éléments suivants :

- [Java JDK 17 ou supérieur](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
- [IntelliJ IDEA](https://www.jetbrains.com/idea/download/?section=windows)
- [Docker Desktop] (https://docs.docker.com/desktop/setup/install/windows-install/)
- [real NVC viewer] (https://www.realvnc.com/en/connect/download/viewer/)

execution 

1 - ouvrir projet dans intellij idea
2 - ouvrir terminal
3 - "mvn clean package" dans le chemin du projet
4 -  docker-compose build
5 - docker-compose up -d
6 - ouvrir real VNC  127.0.0.1
