# TD Interfaces et Implémentation en Java

## Contexte
M2 Intégration de Connaissances  
Structures de données – 2026

Ce TD porte sur la conception orientée objet en Java à travers l’utilisation d’interfaces et de classes abstraites.

---

## Organisation du travail
Vous allez réaliser plusieurs versions de programmes. Il est recommandé de :
- créer plusieurs projets, ou
- organiser votre code en plusieurs packages

---

# Partie 1 — Interface Rectangle

## Objectif
Mettre en place une abstraction commune pour représenter différents types de rectangles.

## Étapes

### 1. Analyse initiale
- Récupérer le code de base depuis Moodle
- Examiner le fonctionnement
- Répondre à la question :
  - Peut-on insérer `r3` et `r4` dans `dessin1` ? Pourquoi ?

### 2. Réflexion sur les solutions
Discuter différentes approches :
- Ajouter une seconde liste pour `Rectangle2pts`
- Créer une classe abstraite ou une interface

### 3. Implémentation avec interface
- Créer une interface `IRectangle`
- Modifier les classes existantes pour implémenter `IRectangle`
- Adapter la classe de dessin
- Mettre à jour le `main` pour tester

### 4. Amélioration avec classe abstraite
- Créer `RectangleABS`
- Factoriser les éléments communs
- Faire hériter :
  - `Rectangle1pt2lg`
  - `Rectangle2pts`

Question : quels avantages apporte cette solution ?

---

# Partie 2 — Interface Carré

## Objectif
Étendre le modèle pour inclure les carrés.

## Étapes

### 1. Création de l’interface
- Créer `Carre` comme sous-interface de `Rectangle`
- Ajouter la méthode :
```java
int cote();
```

### 2. Implémentation
- Créer `Carre1pt1Lg`
  - Défini par :
    - 1 point
    - 1 longueur de côté

### 3. Tests
- Créer 2 carrés dans le `main`
- Appeler la méthode de saisie

### 4. Intégration
- Ajouter les carrés dans le dessin
- Calculer et afficher l’aire moyenne

### 5. Enrichissement du modèle
Adapter les interfaces/classes pour obtenir :
- Point haut-gauche
- Point bas-droite
- Longueur des côtés

### 6. Question de conception
Un rectangle peut-il devenir un carré après sa création ?

- Peut-il être rattaché à l’interface `Carre` a posteriori ?
- Faut-il modifier le design ?

---

# Compétences visées

- Utilisation des interfaces Java
- Conception avec classes abstraites
- Factorisation du code
- Gestion du polymorphisme
- Réflexion sur la modélisation objet

---

# Conseils

- Tester chaque étape progressivement
- Éviter de tout coder d’un coup
- Commenter le code
- Comparer plusieurs designs
