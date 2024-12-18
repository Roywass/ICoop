# Description du jeu


## ICoop

Jeu inspiré du jeu [Fireboy and Watergirl](https://en.wikipedia.org/wiki/Fireboy_and_Watergirl) et plus généralement du genre du RogueLike.

## But du jeu
Le but du jeu est d'arriver jusqu'à la salle du boss et le vaincre, tout cela en gardant les deux personnages en vie.

Pour pouvoir accéder à la salle du boss, il faut récupérer les orbs, les batons et les clés dans les différentes aires de jeu.
Il faudra récupérer suffisamment de ressources (bois et pieces) pour acheter un arc qui permettra de vaincre le boss.

## Lancement du jeu

Le programme principal à lancer est `ch.epfl.cs107.Play`
x
## Contrôles
### Déplacer les personnages :
- **FireBoy: Z,Q,S,D**
- **WaterGirl: I,J,K,L**
### Utiliser un item ou intéragir avec une bombe :
- **FireBoy: E**
- **WaterGirl: U**
### Changer d'item:
- **FireBoy: A**
- **WaterGirl: O**
### Autres touches
- Réinitialiser l'aire : **T**
- Réinitialiser le jeu : **R**
- Interagir avec les PNJ : **G**
- Passer un Dialogue : **Espace**

##  Solution

**Spawn** : C'est l'aire de départ du jeu. Les deux personnages commencent ici. C'est une zone calme où vous pouvez vous préparer avant d'entrer dans les zones plus difficiles.

**OrbWay** : Une aire dans laquelle les personnages doivent résoudre des énigmes liées à l'utilisation combinée des éléments Feu et Eau pour avancer, il est important de récupérer les deux orbes pour aller au bout du jeu.

**Maze** : Un labyrinthe complexe avec des ennemis. Vous devez naviguer dans cet environnement tout en affrontant des créatures hostiles et en récupérant des objets nécessaires à votre progression, tué un maximum d'ennemis (Les deux batons, indispensable pour la suite).

**Arena** : Une zone dans laquelle les personnages seront piégés et devront s'échapper (casser les rocher à l'aide des batons pour récupérer les clés et ainsi faire apparaitre le portail).

**Sanctum Entrance** : La zone finale où le boss vous attend. Pour le vaincre, il faudra avoir récolté suffisamment de ressources (bois et pieces) pour acheter un arc, indispensable pour vaincre le boss. Ainsi, vous pourrez retourner au Spawn à l'aide d'un portail. Il est vivement conseillé de parler deux fois au PNJ avec les deux personnages pour récupérer un arc.

***Fin***