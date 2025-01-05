# Rapport de Projet pour le Jeu Space Harvester

## 1. Introduction

L'objectif de ce projet était de développer un jeu en suivant le principe de conception Model-View-Controller (MVC), assurant une séparation claire entre la logique du jeu, l'affichage et les interactions utilisateur. Ce rapport fournit une explication détaillée des fonctionnalités implémentées, des défis rencontrés et des extensions potentielles. Le jeu intègre des mécaniques principales telles que la collecte de ressources, l'artisanat, le commerce et la gestion de machines, visant à créer une expérience de jeu engageante tout en maintenant la modularité et l'évolutivité.

## 2. Fonctionnalités Implémentées

### 2.1 Cadre du Jeu : Architecture MVC

Pour établir un cadre robuste pour le jeu :

- **GameModel**, **GameView** et **GameController** ont été créés en tant que composants principaux du modèle MVC.
- Cette séparation garantit que la logique du jeu (Model), l'affichage (View) et les entrées utilisateur (Controller) restent indépendants, améliorant ainsi la maintenabilité et l'évolutivité.
- **GameModel** gère l'état central du jeu, y compris la grille, les entités, les états du joueur et les interactions avec les ressources.
- **GameView** se concentre sur l'affichage des composants visuels comme la grille, les entités et l'interface utilisateur, garantissant que tous les éléments visuels sont dérivés de l'état du modèle.
- **GameController** agit comme un intermédiaire, traitant les entrées utilisateur (clavier et souris) et mettant à jour à la fois le modèle et la vue selon les besoins. Il gère également les tâches événementielles, telles que le déclenchement d'interactions ou d'événements d'artisanat.

### 2.2 Grille et Placement des Entités

- Une classe **Grid** a été implémentée pour fournir un système structuré permettant de placer et de gérer les entités du jeu. Cela garantit que toutes les entités ont une position spécifique et peuvent interagir dans une limite définie.
- La grille prend en charge le placement et la récupération dynamiques des entités à l'aide d'une structure `List<Entity>`, permettant une gestion flexible des différents types d'entités.
- Une classe abstraite **Entity** a été introduite pour standardiser le comportement de tous les objets du jeu. Les fonctionnalités clés incluent :
  - La méthode abstraite `render()` pour imposer un rendu cohérent pour toutes les entités dérivées.
  - Une logique centralisée pour la position et les interactions au sein de la grille.
- Cette approche permet l'ajout transparent de nouvelles entités, car elles n'ont qu'à hériter de **Entity** et implémenter les méthodes requises.

### 2.3 Joueur et Mouvement Directionnel

- La classe **Player**, héritée de **Entity**, représente le personnage contrôlable dans le jeu.
- Pour faciliter la logique directionnelle et les interactions avec les voisins, un `enum Direction` a été introduit. Cela simplifie la détermination des positions relatives, telles que l'entité devant le joueur.
- L'attribut `direction` dans la classe Player permet un contrôle précis de l'orientation et du comportement du joueur.
- **KeyHandler**, une classe interne de **GameController**, a été implémentée pour mapper les entrées clavier (par exemple, les touches fléchées) au mouvement du joueur. Elle utilise l'interface `KeyListener` et fournit une méthode simplifiée pour gérer les pressions et relâchements de touches.

### 2.4 Système de Ressources

- La classe **Resource** sert de base aux ressources du jeu. Deux sous-classes spécialisées ont été développées :
  - **LaboriousResource** : Représente des ressources nécessitant des temps de collecte plus longs. Les joueurs sont temporairement immobilisés pendant le processus de collecte.
  - **TimedResource** : Représente des ressources avec des fenêtres de collecte limitées, ajoutant une couche d'urgence au gameplay.
- La logique d'interaction pour ces ressources a été gérée via les méthodes `handleInteraction()` dans **GameController**, qui différencient les mécanismes de collecte.
- Pour améliorer la modularité et la réutilisabilité, des méthodes telles que `renderResource()` et `renderBar()` ont été implémentées pour simplifier la visualisation des ressources, y compris les barres de progression pour les interactions temporisées.
- Pour **LaboriousResource**, un attribut `isBlocked` a été ajouté à la classe Player, empêchant le mouvement pendant le processus de collecte. Les méthodes Getter et Setter ont été implémentées pour gérer cet état.

### 2.5 Système d'Inventaire

- Une classe **Inventory** a été implémentée pour gérer les ressources collectées à l'aide d'une `Map<String, Integer>`. Cette approche permet un suivi flexible des quantités et types de ressources.
- Chaque instance de **Resource** comprend un attribut `inventoryName` pour une identification facile dans l'inventaire.
- La classe Player a été étendue avec une instance **final Inventory**, assurant une intégration transparente avec d'autres mécaniques de jeu comme l'artisanat et le commerce.
- Une **InventoryView** (héritée de `JFrame`) a été développée pour afficher visuellement l'inventaire. Elle comprend :
  - Une liste de ressources et leurs quantités.
  - Des mises à jour dynamiques basées sur les changements d'inventaire.
  - Une interface conviviale déclenchée par la touche "I".
- Des fonctionnalités supplémentaires incluent des méthodes pour ajouter, supprimer et mettre à jour les ressources, permettant des scénarios de gameplay dynamiques tels que l'artisanat et le commerce de ressources.

### 2.6 Système d'Artisanat

- Les recettes d'artisanat ont été implémentées via la classe **Recipe**, avec deux sous-classes spécialisées :
  - **InstantaneousRecipe** : Représente des recettes qui sont fabriquées immédiatement après application.
  - **TemporizedRecipe** : Représente des recettes nécessitant un délai, ajoutant de la profondeur stratégique au processus d'artisanat.
- Une classe **RecipeManager** a été développée pour stocker et gérer les recettes d'artisanat. Les recettes sont stockées dans une liste statique centralisée pour un accès facile et une évolutivité.
- La classe **Inventory** a été étendue avec une méthode `applyRecipe(Recipe recipe)` pour permettre l'artisanat. Cette méthode vérifie la disponibilité des ressources, déduit les matériaux nécessaires et ajoute l'objet fabriqué à l'inventaire.
- **InventoryView** a été mise à jour pour prendre en charge les interactions d'artisanat, offrant une expérience utilisateur transparente pour sélectionner et appliquer des recettes.

### 2.7 Système de Marché

- Une classe **Market**, héritée de **Entity**, a été développée pour faciliter le commerce des ressources et des machines.
- Les prix des ressources et des machines sont gérés via deux maps :
  - `Map<String, Integer> resourcePrices`
  - `Map<String, Integer> machinePrices`
- Les prix sont initialisés dynamiquement dans la méthode `initializePrices()`, permettant une expansion future et une dynamique de marché.
- Une **MarketView** a été créée pour permettre les interactions des joueurs avec le marché. Cette interface permet aux joueurs de :
  - Acheter des ressources ou des machines en utilisant la monnaie du jeu.
  - Vendre des ressources excédentaires pour un profit.
- La classe **Inventory** comprend un attribut `money` pour suivre la monnaie du joueur, permettant une intégration transparente avec le système de marché.

### 2.8 Système de Machines

- Les classes **Machine**, **HarvestMachine** et **FactoryMachine** ont été implémentées pour ajouter de la profondeur à la gestion des ressources et à l'artisanat.
- Les fonctionnalités communes ont été encapsulées dans la classe de base Machine, tandis que les comportements spécifiques ont été définis dans les sous-classes.
- Une classe **MachineAttributes** a été introduite pour gérer les propriétés spécifiques des machines, telles que :
  - **Vitesse** : Détermine le taux de collecte des ressources ou d'artisanat.
  - **Capacité** : Limite la quantité de ressources qu'une machine peut contenir.
  - **Fragilité** : Ajoute une chance de panne des machines, augmentant la complexité stratégique.
- **HarvestMachine** :
  - Cible des ressources spécifiques pour une collecte automatisée.
  - Inclut un attribut `targetResourcePosition` pour identifier la ressource qu'elle récolte.
  - Implémente une logique personnalisée dans la méthode `performAction()`, périodiquement déclenchée par un `Timer` dans GameController.
- **FactoryMachine** :
  - Traite des recettes pour produire de nouveaux objets.
  - Inclut un attribut `selectedRecipe`, permettant aux joueurs d'attribuer des recettes spécifiques à la machine.
  - S'intègre parfaitement au système d'artisanat, permettant une production automatisée.
- Les vues d'interaction, telles que **HarvestMachineView**, offrent aux joueurs un contrôle détaillé et une surveillance de l'état de leurs machines.

### 2.9 Sauvegarde et Chargement du Jeu

- Une interface personnalisée **Serializable** a été implémentée pour permettre la sauvegarde et le chargement de l'état du jeu en format lisible par l'humain, garantissant la compatibilité avec les éditeurs textuels.
- Les composants clés comme Grid, Entity, Inventory et Recipe ont été étendus avec des méthodes `serialize()` pour convertir leur état en formats stockables.
- **GameModel** inclut une méthode `saveGame()` qui écrit les données sérialisées dans un fichier. Cette méthode garantit que toutes les données pertinentes du jeu, y compris l'état du joueur et les entités de la grille, sont préservées.
- Une méthode statique `loadGame()` reconstruit l'état du jeu à partir des données sauvegardées. Des méthodes auxiliaires, telles que `ParseInventory` et `CreateResource`, gèrent la complexité lors du processus de désérialisation.
- Pour simplifier la recréation des recettes, un index unique a été attribué à chaque instance de Recipe, stocké dans le RecipeManager. Cela permet de restaurer facilement les recettes à l'aide de leurs indices correspondants.

### 2.10 Fonctionnalités Supplémentaires

- **Panneau des Paramètres** : Une classe **GlobalSettings** a été implémentée pour stocker les paramètres configurables du jeu. Le **SettingsPanel** offre une interface conviviale pour modifier ces paramètres, accessible depuis l'écran d'accueil.
- **MouseHandler** : Un système de pathfinding basé sur BFS a été ajouté à GameController, permettant aux joueurs de naviguer dans la grille en cliquant sur une destination. Des fonctionnalités supplémentaires de la souris incluent l'ouverture de l'inventaire et le placement des machines.
- **MainPanel** : Combine la grille du jeu avec une barre latérale pour afficher les visuels des ressources et des machines, améliorant l'interface utilisateur.
- **Écran d'Accueil** : Propose des options pour démarrer une nouvelle partie, continuer une partie sauvegardée ou quitter. Le bouton "Continuer une Partie Sauvegardée" nécessitait l'intégration du système de sauvegarde/chargement pour des transitions transparentes.

## 3. Diagramme de Conception des Classes

Voici un espace réservé pour le diagramme de conception des classes :

![ClassDesignDiagram](D:\upcite\POO\space-harvester\ClassDesignDiagram.png)

## 4. Problèmes Connus et Limitations

1. **Codage en Dur de la Taille de la Grille** : Les dimensions de la grille ont été codées en dur, rendant les ajustements globaux difficiles et sujets à des erreurs.
2. **Logique d'Action des Machines** : La méthode `performAction` pourrait être davantage optimisée pour mieux simuler des interactions réalistes entre les joueurs, les ressources et l'artisanat.
3. **Esthétique** : Les conceptions visuelles des entités et des vues sont basiques, limitant la qualité globale de la présentation. Des améliorations des éléments artistiques et de la conception de l'interface utilisateur amélioreraient considérablement l'attrait du jeu.
4. **Duplication de Code** : Certaines méthodes dans GameController, telles que la gestion des interactions et le placement des machines, contiennent une logique répétitive qui pourrait être refactorisée pour une meilleure modularité.

## 5. Extensions Potentielles

1. **Effets Sonores** : Ajouter un retour audio pour les actions des joueurs, les interactions avec les ressources et les opérations des machines améliorerait l'immersion.
2. **Déblocage Dynamique des Recettes** : Introduire des mécanismes de déblocage des recettes liés à la progression des joueurs, à des machines spécifiques ou à des jalons.
3. **Système d'Entrepôt** : Implémenter un stockage et une récupération automatisés des ressources à l'aide de drones ou de convoyeurs, approfondissant le gameplay et s'intégrant au thème Space Harvester.
4. **Nouveaux Mondes** : Ajouter des mécanismes de trou de ver pour transporter les joueurs vers de nouveaux mondes avec des défis, des ressources et des machines uniques. Chaque monde pourrait comporter des mécaniques de jeu distinctes, enrichissant encore le jeu.
5. **Mode Multijoueur** : Explorer la possibilité d'une version multijoueur, permettant un gameplay coopératif ou des systèmes de commerce compétitifs.
6. **Art et Animations Améliorés** : Améliorer l'attrait visuel du jeu en incorporant des sprites mieux conçus, des animations et des éléments d'interface utilisateur.

## 6. Conclusion

Ce projet a réussi à implémenter un jeu fondamental en utilisant le modèle MVC, intégrant des fonctionnalités telles que le mouvement des joueurs, la collecte de ressources, l'artisanat, le commerce et la sauvegarde/le chargement. Malgré certaines limitations, la conception offre un cadre robuste pour de futures extensions et améliorations. La nature modulaire de la base de code permet une intégration transparente de nouvelles fonctionnalités, garantissant la viabilité et l'évolutivité à long terme.

Les décisions de conception détaillées, telles que l'abstraction des entités et la modularisation des systèmes d'artisanat et de ressources, garantissent que le jeu est adaptable aux exigences futures. Le projet représente une base solide pour un développement itératif et met en lumière le potentiel d'une créativité et d'une innovation accrues.