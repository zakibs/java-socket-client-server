# Java Client–Server Socket Application

## 📌 Description
Ce projet est une application simple en Java qui illustre le fonctionnement d’une architecture **Client–Serveur** en utilisant les **Sockets**.  
Le serveur attend une connexion d’un client, et le client se connecte au serveur via une adresse IP et un port définis.

Ce projet a été réalisé dans un but pédagogique afin de comprendre les bases de la communication réseau en Java.

---

## 🗂️ Structure du projet

tp-server.cl/
│
├── server/
│ ├── Server.java
│ └── Server.class
│
└── client/
├── Client.java
└── Client.class

yaml
Copier le code

- `server` : contient la classe `Server` qui démarre le serveur.
- `client` : contient la classe `Client` qui se connecte au serveur.

---

## ⚙️ Technologies utilisées

- Java
- ServerSocket
- Socket
- Visual Studio Code
- PowerShell (Terminal)

---

## ▶️ Comment exécuter le projet

### 1️⃣ Ouvrir le projet dans VS Code
Ouvrir le dossier parent `tp-server.cl`.

---

### 2️⃣ Compiler les fichiers Java
Depuis le terminal, placer-vous dans le dossier `tp-server.cl` :

```bash
javac server/Server.java client/Client.java
3️⃣ Lancer le serveur
Dans un premier terminal :

bash
Copier le code
java server.Server
Le serveur démarre et attend une connexion.

4️⃣ Lancer le client
Dans un second terminal :

bash
Copier le code
java client.Client
Le client se connecte alors au serveur.

🎯 Objectifs pédagogiques
Comprendre le modèle Client–Serveur

Apprendre l’utilisation des sockets en Java

Savoir organiser un projet Java avec des packages

Exécuter plusieurs programmes Java simultanément

👨‍🎓 Auteur
Projet réalisé par un étudiant en informatique dans le cadre d’un TP Java.

yaml
Copier le code

---

## ✅ Conseil pour ton prof

Si tu veux faire **très propre**, ajoute dans GitHub :
- un commit message :  
Initial commit - Java client-server socket application

yaml
Copier le code

---

Si tu veux, je peux aussi :
- adapter le README au **style universitaire marocain**
- le rendre **plus court**
- ou ajouter une **section Conclusion / Perspectives**

Dis-moi 👍