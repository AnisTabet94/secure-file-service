# Secure File Service

Application permettant l'upload, le stockage et le téléchargement sécurisé de fichiers avec contrôle antivirus.

---

# Fonctionnalités

## Backend Spring Boot

- Upload de fichiers
- Stockage des métadonnées en base de données
- Stockage physique des fichiers
- Analyse antivirus avant validation
- Téléchargement uniquement des fichiers validés
- Gestion des statuts de scan

### Statuts possibles

| Statut | Description |
|---|---|
| `CLEAN` | Fichier validé |
| `INFECTED` | Fichier détecté comme infecté |
| `ERROR` | Erreur lors de l'analyse |

---

## Frontend React + TypeScript

- Interface d'upload
- Liste des fichiers chargés
- Affichage :
    - Nom du fichier    
    - Date de création
    - Taille
    - Statut antivirus

---

# Architecture

```
secure-file-service

├── Backend
|   ├── Config
│   ├── Controller
│   ├── DTO
│   ├── Entity
│   ├── Exception
│   ├── Mapper
│   ├── Repository
│   ├── Service
│
├── Frontend
│   ├── React
│   └── TypeScript
│
└── Infrastructure
    ├── PostgreSQL
    └── ClamAV
```

---

# Technologies utilisées

## Backend

- Java 21
- Spring Boot 3.5.3
- Spring Web
- Spring Data JPA
- Hibernate
- Maven

## Base de données

- PostgreSQL 16

## Choix Antivirus

L'application utilise ClamAV qui est un logiciel libre permettant d'analyser des fichiers à la recherche de virus.

Le service Spring Boot communique avec ClamAV via le protocole TCP INSTREAM.

L'outils ClamAV permet de :
- Isoler le composant antivirus
- Pouvoir remplacer ClamAV par un autre moteur ultérieurement
- Ne pas embarquer l'antivirus dans l'application

## Stockage

Les fichiers sont stockés sur le système de fichiers local.
Les métadonnées sont stockées dans PostgreSQL.

## Frontend

- React
- TypeScript
- Vite

---

# Prérequis

Installer :

- Java 21
- Maven
- Node.js
- Docker

---

# Démarrage de l'environnement

## Lancer PostgreSQL et ClamAV

Depuis la racine du projet :

```bash
docker compose up -d
```

Services démarrés :

| Service | Port |
|---|---|
| PostgreSQL | 5432 |
| ClamAV | 3310 |

---

# Configuration Backend

Fichier :

```
src/main/resources/application.yml
```

---

# Lancer le backend

Depuis le dossier backend :

```bash
mvn spring-boot:run
```

Application disponible :

```
http://localhost:8080
```

---

# API REST

## Upload d'un fichier

### POST

```
/api/files
```

Type :

```
multipart/form-data
```

Paramètre :

```
file : fichier à envoyer
```

Réponse :

```json
{
  "id": "uuid",
  "fileName": "document.pdf",
  "size": 24500,
  "status": "CLEAN",
  "createdAt": "2026-07-21T14:30:00"
}
```

---

## Liste des fichiers

### GET

```
/api/files
```

---

## Télécharger un fichier

### GET

```
/api/files/{id}/download
```

Un fichier peut être téléchargé uniquement si son statut est :

```
CLEAN
```

---

# Gestion antivirus

Lors de l'upload :

```
Client (Interface Front)
  |
  v
Spring Boot (API)
  |
  v
Sauvegarde temporaire (/uploads)
  |
  v
ClamAV Scan
  |
  +---- CLEAN (fichier valide)
  |
  +---- INFECTED (fichier corrompu)
  |
  v
Sauvegarde en base de données (Postgres)
```

---

# Tests

Lancer les tests backend :

```bash
mvn test
```

---

# Améliorations possibles

- Authentification utilisateur
- Gestion des droits d'accès
- Pagination de la liste des fichiers
- Historisation des scans

---

# Auteur

Projet réalisé dans le cadre d'un exercice technique.