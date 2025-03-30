# Dragon Tamer: Clash of Dragons and Empire

## A Mini Java Strategy Adventure Game
The Dragon Tamer: Clash of Dragons and Empire is a strategy adventure game where the Dragon Tamer must summon and gather scattered dragons(each with same battle power), while avoiding the patrolling soldiers(if encountered,competing for the total combat power of both the dragons and the soldiers).The ultimate goal is to collect enough dragon power and lead them to the other side of the space to launch a decisive attack and overthrow the empire.

*Target Audience*:  
This game is designed for players who enjoy simple adventure and strategy games.

### Key Features:
- A brave dragon tamer as the main character
- A space with multiple dragons(Each has same battle power) are randomly scattered
- Soldiers patrolling the area, posing threats to the tamer
- Winning condition: gather dragons with sufficient collective battle power and successfully guide them to the other side of the space to attack and defeat the empire 


## User Stories

1. **As a user, I want to be able to control the dragon tamer's movement within the bottom-left region**  
   This will allow the user to move the dragon tamer within the designated bottom-left corner of the screen using arrow key to gather dragons while avoiding patrolling soldiers.

2. **As a user, I want to be able to summon dragons scattered randomly in the space**  
   The user will need to move the dragon tamer to each dragon, summoning them as they progress through the game.

3. **As a user, I want to encounter patrolling soldiers with same battle power randomly placed on the map**
   The game will display the position of each patrolling soldiers(with same battle power), who are randomly appeared. The user must avoid the soldiers while gathering dragons. If the dragon tamer encounter a soldier, her dragons' total battle power will be compared to the soldier’s.(if the dragon's battle power is lower, then the game will be lost)

4. **As a user, I want to be able to add more dragons to the space**
   The user will be able to place additional dragons in the space, strategically increasing the dragon's total battle power.

5. **As a user, I want to view a list of all collected dragons including their positions, types, battle power, summoned    status and the total power in real time.**
   The user will be able to view each dragon’s positions, types, individual battle power, summoned status, and the total power in a list, which helps the user strategize for battles against soldiers and the final confrontation with the empire.

6. **As a user, I want to lead all collected dragons to attack the empire in the top-right corner**
   Once the user let the dragon tamer gather the dragons of sufficient power, the dragon tamer will lead them to the empire(located in the top-right corner) to attack the empire.(The game is only won when the total batter power of the dragons is greater than that of the empire.)

7. **As a user, I want to see feedback when I successfully defeat the empire**  
   The game will show a victory message upon completing the task.

8. **As a user, I want to be able to manually save the entire game state**
    The user will have an option to save all current progress—including the tamer’s position, collected dragons, soldier placements, and the empire’s status—so that they can pause and return later without losing any progress.

9. **As a user, I want to be able to load a previously saved game state from a file**
   The user will be able to restore the game exactly to the saved point, ensuring no collected dragons, positions, or progress are lost when resuming play at a later time.

## Instructions for End User
- You can generate the first required action related to the user story "adding multiple Dragons to the Game Map" by clicking the "Add Dragon" button located at the top of the game window. Each click will add a new Dragon to a random unoccupied position on the game map. The new Dragon will appear on the game board, allowing you to collect it with the Tamer.

- You can view the collected Dragons by clicking the "View Collected Dragons" button located at the top of the game window. Clicking this button will display a dialog listing all the Dragons that have been collected by the Tamer. This helps you keep track of your progress in the game.

- You can generate the second required action related to the user story "removing Dragons from the Game Map" by clicking the "Remove Dragon" button located at the top of the game window. Each click will remove the most recently added Dragon from the game map, updating the game board accordingly.

- You can view the remaining Dragons by clicking the "View Remaining Dragons" button located at the top of the game window. Clicking this button will display a dialog listing all the Dragons that have not yet been collected by the Tamer, allowing you to see which Dragons are still available to collect.

- You can locate my visual component by observing the grid-based game board displayed at the center of the window. This board displays:

The Tamer (T) with their current power.

The Empire (E) with its battle power.

Dragons (D) with their power level and position.

Collected Dragons appear as "Collected".

Soldiers (S) with their power level.

- You can save the state of my application by clicking the "Save Game" button located at the top of the game window. This will save the current state of the game, including the positions of all game elements and collected dragons, to a JSON file named gameSave.json.

- You can reload the state of my application by clicking the "Load Game" button located at the top of the game window. This will load the previously saved game state from the gameSave.json file, restoring all game elements to their saved positions.

## Phase 4: Task 2
- === Event Log ===
- Dragon7 on (7, 3) was added to the game.
- Dragon8 on (2, 8) was added to the game.
- Dragon8 on (2, 8) was removed from the game.
- 🐉 Collected Dragons:
- - Dragon5 | Power: 30 | Position: (3, 5)
- - Dragon4 | Power: 30 | Position: (5, 0)  
- 🐉 Remaining Dragons on the Map:
- - Dragon1 | Power: 30 | Position: (0, 5)
- - Dragon2 | Power: 30 | Position: (4, 0)
- - Dragon3 | Power: 30 | Position: (8, 4)
- - Dragon6 | Power: 30 | Position: (1, 5)
- - Dragon7 | Power: 30 | Position: (7, 3)
- =================

## Phase 4: Task 3
- One area that could benefit from refactoring is the dependency between the UI and the model. Currently, the GameGUI class accesses the GameMap and other model classes directly, which creates tight coupling between the UI and the underlying logic. Introducing a controller layer between the UI and the model could decouple these components. The controller would handle user actions, interact with the model, and update the view. This would make the UI more modular and easier to test in isolation, as well as make the application more scalable for future enhancements.







   


