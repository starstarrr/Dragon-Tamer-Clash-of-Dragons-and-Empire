# Dragon Tamer: Clash of Dragons and Empire

## A Mini Java Strategy Adventure Game
The Dragon Tamer: Clash of Dragons and Empire is a strategy adventure game where the Dragon Tamer must summon and gather scattered dragons(each with unique battle power), while avoiding the patrolling soldiers(if encountered,competing for the total combat power of both the dragons and the soldiers).The ultimate goal is to collect enough dragon power and lead them to the other side of the space to launch a decisive attack and overthrow the empire.

*Target Audience*:  
This game is designed for players who enjoy simple adventure and strategy games.

### Key Features:
- A brave dragon tamer as the main character
- A space with multiple dragons(Each has unique battle power) are randomly scattered
- Soldiers patrolling the area, posing threats to the tamer
- Winning condition: gather dragons with sufficient collective battle power and successfully guide them to the other side of the space to attack and defeat the empire 


## User Stories

1. **As a user, I want to be able to control the dragon tamer's movement within the bottom-left region**  
   This will allow the user to move the dragon tamer within the designated bottom-left corner of the screen using arrow key to gather dragons while avoiding patrolling soldiers.

2. **As a user, I want to be able to summon dragons scattered randomly in the space**  
   The user will need to move the dragon tamer to each dragon, summoning them as they progress through the game.

3. **As a user, I want to encounter patrolling soldiers with varying battle power randomly placed on the map**
   The game will display the position of each patrolling soldiers(with different battle power), who are randomly appeared. The user must avoid the soldiers while gathering dragons. If the dragon tamer encounter a soldier, her dragons' total battle power will be compared to the soldier’s.(if the dragon's battle power is lower, then the game will be lost)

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
   


