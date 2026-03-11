# ICoop

2D cooperative dungeon adventure built in Java (PlayEngine – EPFL), inspired by the classic Fire Boy and Water Girl. Developed as part of the CS-107 Introduction to Programming course.

Two players explore a mysterious dungeon simultaneously, fight enemies, collect items, interact with NPCs, and take down the final boss — Kcolrog.

## Gameplay

- Two characters (Red and Blue player) with cooperative local multiplayer
- Multiple zones to explore: Arena, Maze, and more
- Weapons, projectiles (magic, bombs), healing items and coins to collect
- NPC dialogue system to progress through the adventure
- Final boss fight with ranged attacks and conditional vulnerability

## Controls

| Action | Player 1 (Red) | Player 2 (Blue) |
|---|---|---|
| Move | `Z Q S D` | `I J K L` |
| Switch item | `A` | `U` |
| Use item | `E` | `O` |
| Interact (NPC) | `G` | `G` |

- `Space` — next dialogue
- `T` — reset current level
- `R` — restart game

## Technical highlights

- Double dispatch via `ICoopInteractionVisitor` for clean entity interactions
- Cell behavior abstraction (`canWalk` / `canFly`) allowing projectiles to cross unwalkable zones
- State management per player: inventory, immunity, active element

## Extensions

- Full final boss implementation (Kcolrog)
- Extended map with new explorable zones
- Advanced elemental wall interactions
- Flying projectiles

## Stack

Java — PlayEngine (EPFL) — Maven

## Run

```bash
git clone https://github.com/Roywass/ICoop.git
cd ICoop
mvn clean compile
```
