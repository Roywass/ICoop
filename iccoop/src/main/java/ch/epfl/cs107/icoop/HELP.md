# Description du jeu


## ICoop

Jeu inspiré du jeu [Fireboy and Watergirl](https://en.wikipedia.org/wiki/Fireboy_and_Watergirl) et plus généralement du genre du RogueLike.

## But du jeu
Le but du jeu est d'arriver jusqu'à la salle du boss et le vaincre, tout cela en gardant les deux personnages en vie.

Pour pouvoir accéder à la salle du boss, il faut récupérer les orbs, les batons et les clés dans les diffrentes aires de jeux.
Il faudra récupérer suffisament de ressources (bois et pieces) pour acheter un arc qui permettra de vaincre le boss.

## Lancement du jeu

Le programme principal à lancer est `ch.epfl.cs107.Play`

## Contrôles
### Déplacer les personnages :
- **FireBoy: Z,Q,S,D**
- **WaterGirl: I,J,K,L**
### Utiliser un item:
- **FireBoy: E**
- **WaterGirl: U**
### Changer d'item:
- **FireBoy: A**
- **WaterGirl: O**
### Autres touches
- Réinitialiser l'aire : **T**
- Réinitialiser le jeu : **R**
- Intéragir avec les PNJ : **G**
- Passer un Dialogue : **Espace**

##  Solution

**Spawn** : C'est l'aire de départ du jeu. Les deux personnages commencent ici. C'est une zone calme où vous pouvez vous préparer avant d'entrer dans les zones plus difficiles.

**OrbWay** : Une aire où les personnages doivent résoudre des énigmes liées à l'utilisation combinée des éléments Feu et Eau pour avancer

**Maze** : Un labyrinthe complexe avec des ennemis. Vous devez naviguer dans cet environnement tout en affrontant des créatures hostiles et en récupérant des objets nécessaires à votre progression.

**Arena** : Une zone dans laquel les personnages seront piégés et devront s'échapper.

**Sanctum Entrance** : La zone finale où le boss vous attend. Vous pourrez aussi, si vous avez récolté assez de ressources, vous équiper comme il faut pour le vaincre. 