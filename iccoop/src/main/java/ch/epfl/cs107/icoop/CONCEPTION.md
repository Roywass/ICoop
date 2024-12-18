# Conception


## Ajout d'interface

### public interface DamageType {}
- Cette interface définit le comportement des entités qui peuvent prendre des dégâts.

### public interface ICoopRockAndObstacle {}
- Cette interface permet de faciliter l'ajout massif de rochers et d'obstacles dans une aire.

## Extensions

- *Nouvelle aire* : La porte du manoir mène à une nouvelle aire appelée SanctumEntrance.

- *Collecte de pièces* :
    - Les monstres lâchent des pièces lorsqu'on les tue.
    - Il existe des pièces de différentes valeurs (en fonction de leur rareté).
    - Un système d'affichage permet de connaître le nombre de pièces dans l'inventaire.

- *Collecte de bois* :
    - Le bois peut être collecté en frappant les arbustes (il faut les taper deux fois à l'épée).
    - Un système d'affichage semblable à celui des pièces est mis en place.

- *Ressources* :
    - Les ressources (pièces et bois) sont communes aux deux joueurs.

- *PNJ* :
    - Un PNJ dans Spawn donne des indications sur le but du jeu et l'utilité des ressources.
    - Un deuxième PNJ dans SanctumEntrance permet d'échanger un certain nombre de pièces et de bois contre un arc à flèches.
    - Les PNJ communiquent avec les joueurs via des dialogues.

- *Utilisation de l'arc* :
    - L'arc est ajouté directement dans l'inventaire après l'échange.
    - Il peut être utilisé par les joueurs pour attaquer les ennemis à distance.

- *Boss final* :
    - Le jeu se termine lorsque le boss final, situé dans SanctumEntrance, est vaincu.