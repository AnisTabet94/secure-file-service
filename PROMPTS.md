# Prompts utilisés avec l'IA

L'IA a été utilisée comme outil d'aide à la conception et au développement du projet.
L'objectif de l'utilisation de l'IA était de m'aider à :
- structurer l'architecture du projet
- identifier les bonnes pratiques Spring Boot
- challenger certains choix d'implémentation

---

## 1. Architecture du projet

**Prompt :**

```
Je dois développer un micro-service de gestion sécurisée de fichiers avec Spring Boot et React.

Le service doit permettre :
- l'upload de fichiers 
- le stockage des métadonnées 
- l'analyse des fichiers avec un antivirus
- le téléchargement uniquement des fichiers validés.

Propose-moi une architecture adaptée.
```

La réponse m'a permis de structurer le projet avec :
- Controller 
- Service  
- Repository 
- Entity 
- Configuration 
- Exception

---

## 2. Intégration antivirus

**Prompt :**

```
Quels outils open source peuvent être utilisés pour analyser des fichiers uploadés dans une application backend ?
```
La réponse m'a proposé ClamAV.

```
Comment intégrer ClamAV dans une application Spring Boot pour analyser un fichier et récupérer le résultat du scan ?
```
La solution retenue est une communication avec le service ClamAV via un appel TCP INSTREAM.

---

## 3. Mise en place du workflow antivirus

**Prompt :**

```
Comment concevoir le workflow d'un upload de fichier sécurisé avec une analyse antivirus ?

Je souhaite garantir qu'un fichier non analysé ou infecté ne puisse jamais être téléchargé.
```

Cette réflexion a conduit à la création des statuts :

- CLEAN
- INFECTED
- ERROR

avec le flux :

Upload
→ Scan ClamAV
→ CLEAN / INFECTED / ERROR

---

## 4. Gestion du stockage des fichiers

**Prompt :**

```
Comment sécuriser le stockage physique des fichiers ?
Quelles sont les bonnes pratiques pour éviter les problèmes de sécurité liés aux noms de fichiers et aux chemins ?

```
Cette réflexion a conduit à la mise en place de :
- génération d'un UUID pour le nom physique 
- séparation entre nom utilisateur et nom stockage 
- stockage des fichiers dans un répertoire /uploads

---

## 5. Mise en place du frontend React TypeScript

**Prompt :**

```
Je possède une API Spring Boot permettant l'upload et la consultation des fichiers.
Propose-moi une interface React TypeScript permettant :
- l'envoi d'un fichier 
- l'affichage de la liste des fichiers 
- l'affichage du statut antivirus 
- le téléchargement uniquement des fichiers validés
```

Création des composants :
- FileUpload : pour l'upload d'un fichier
- FileList : pour afficher la liste des fichiers dans un tableau avec les métadonnées
- affichage des statuts.


---

## 6. Relecture et amélioration du code

**Prompt :**

```
Obtenir un regard critique sur l'implémentation.

Voici une classe Java Spring Boot.
Analyse ce code :
- détecte les problèmes potentiels 
- propose des améliorations 
```

Les suggestions ont permis de réfléchir à :
- la séparation des responsabilités notamment sur les services FileService, ClamAvService et AntivirusService
- la réflexion autour de l'utilisation de DTO pour séparer les objets métier des objets exposés par l'API
- la gestion des erreurs avec les exceptions

Les suggestions ont proposé des améliorations pour ajouter :
- l'authentification utilisateur
- la gestion des droits d'accès
- la pagination de la liste des fichiers

---

## Conclusion

L'utilisation de l'IA a principalement servi comme outil d'aide à la conception, aux choix techniques et à l'exploration des différentes solutions possibles.

Les propositions générées ont été analysées puis adaptées aux contraintes du projet. Les choix finaux restent basés sur une analyse technique et les besoins fonctionnels de l'exercice.