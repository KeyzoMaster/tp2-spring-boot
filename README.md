# TP 2 - Bibliotheque API

Projet Spring Boot realisant le sujet du TP sur le developpement d'une API REST avec validation et stockage en memoire.

## Prerequis

- Java 17
- Maven 3.9+

## Lancer l'application

```bash
mvn spring-boot:run
```

L'API sera disponible sur `http://localhost:8080`.

## Endpoints

- `GET /api/livres` : liste tous les livres
- `GET /api/livres/{id}` : retourne un livre par son identifiant
- `POST /api/livres` : ajoute un livre
- `PUT /api/livres/{id}` : modifie un livre
- `DELETE /api/livres/{id}` : supprime un livre
- `GET /api/livres/recherche?titre=...&auteur=...` : recherche par titre et/ou auteur

## Exemple de payload valide

```json
{
  "titre": "Clean Code",
  "auteur": "Robert C. Martin",
  "isbn": "9780132350884",
  "anneePublication": 2008,
  "disponible": true
}
```

## Validation geree

- `titre` obligatoire
- `auteur` obligatoire
- `isbn` obligatoire et compose de 13 chiffres
- `anneePublication` comprise entre 1450 et 2026

## Collection Postman

Une collection est disponible dans `postman/BibliothequeAPI.postman_collection.json`.
