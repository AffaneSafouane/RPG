# Mini-Projet RPG Textuel (JAVA)

## Objectif du projet
Ce mini-projet a pour but de créer un **jeu de rôle textuel (RPG)** dans lequel le joueur interagit via la console.  
Le joueur incarne un personnage évoluant dans un donjon, devant combattre des monstres, gérer son inventaire et atteindre la sortie.

Ce projet met en pratique les **principes fondamentaux de la programmation orientée objet** (POO) et le **polymorphisme** en Java.

---

## Structure générale du projet

![Diagramme de classe RPG.png](Diagramme%20de%20classe%20RPG.png)

Le projet est organisé autour de plusieurs domaines fonctionnels bien distincts :

| Domaine | Classes principales | Rôle |
|----------|--------------------|------|
| **Personnages et créatures** | `Personnage`, `Joueur`, `Elfe`, `Monstre`, `MonstreMoyen`, `Caste` | Gèrent les entités vivantes, leurs caractéristiques, et les interactions de combat |
| **Objets et équipement** | `Arme`, `Potion`, `Inventaire`, `CatalogueArme`, `CataloguePotion`, `ArmeFactory`, `PotionFactory`, `TypeArme`, `TypePotion` | Représentent les objets achetables et utilisables par le joueur |
| **Monde de jeu** | `Carte`, `Case`, `TypeCase` | Représentent la carte du donjon sous forme de matrice 2D et gèrent la position du joueur et des monstres |
| **Logique du jeu** | `Jeu` | Contient la boucle principale, les menus, la logique des combats et des déplacements |
| **Interface console** | `IVue`, `ConsoleVue` | Gèrent l'affichage et les entrées du joueur via la console |
| **Fabrication d'objets (Factory)** | `JoueurFactory`, `MonstreFactory`, `ArmeFactory`, `PotionFactory` | Simplifient la création d'objets selon leur type ou catégorie |

---

## Principes de conception orientée objet

### Abstraction
L'abstraction est utilisée pour séparer les **concepts généraux** des **implémentations concrètes** :
- La classe `Personnage` définit les attributs et comportements communs à tout être vivant (PV, attaque, défense...).
- L'interface `IVue` définit les méthodes d'affichage, indépendamment du mode d'affichage (console, graphique, etc.).

Cela rend le code plus **générique** et **facile à étendre**.

---

### Héritage
L'héritage permet de **spécialiser des comportements** tout en réutilisant le code commun :

- `Joueur` hérite de `Personnage` et ajoute la gestion du mana, de l'argent et de l'inventaire.
- `Elfe` hérite de `Joueur` pour représenter une caste spécifique, avec une méthode `calculerDegats()` adaptée.
- `Monstre` hérite également de `Personnage` et peut-être spécialisé (ex : `MonstreMoyen`) selon la difficulté.
- `Potion` et `GrandePotion` ou `Arme` et `EpeeLegendaire` suivent le même principe.

Cet héritage illustre la hiérarchie naturelle du jeu (êtres vivants → joueurs/monstres → sous-types).

---

### Polymorphisme
Le polymorphisme est au cœur de la logique de combat.  
Les méthodes communes, comme `calculerDegats()` ou `subirDegats()`, sont redéfinies selon le type réel de l'objet.

Exemple :
```java
Personnage attaquant = new Elfe();
Personnage cible = new MonstreMoyen();
attaquant.attaquer(cible); // Appelle automatiquement la version spécifique de calculerDegats()
