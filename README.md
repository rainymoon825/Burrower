# My Personal Project

What will the application do?
- This application is a platformer game, where the map is randomized every time you restart or move on to the next level.
- Because the tiles are placed at random, the player is given a pickaxe and a bomb to remove some blocks if they need to. 
- The tiles won't be completely random however, as that will just turn in to a mining simulator. The blocks will be randomized in groups; for example, a 5*6 block of land might spawn top left, or middle or whereever.
- If the player is able to get through 10 stages without losing all their health to enemies or traps, the player wins. Of course, if they get softlocked and have no bombs or pickaxe durability left, they must restart.

Who will use it?
Anyone willing to play this game. Anyone who's grading this.

Why is this project of interest to you?
I enjoy playing platformer games and thought creating one would be interesting. Especially one that doesn't get repetitive from fixed levels and therefore one playthrough is enough to finish the game, and instead where every playthrough is a bit more unique.
 

## User Story

- As a user, I want to move left and right
- As a user, I want to jump
- As a user, I want to complete the tutorial
- As a user, I want to have a pickaxe
- As a user, I want to attack
- As a user, I want to throw bombs
- As a user, I want to be able to add the durability or the number of bombs to my inventory
- As a user, I want to add items to my inventory
- As a user, I want to always be able to see the amount of health I have left
- As a user, I want to be able to see the list of items I have in my inventory
- As a user, I want to be able to see the list of achievements I have completed

- As a user, when I quit the application, I want the option to save the current state of game (list of items, posX, etc).
- As a user, I want the option to resume from the point I have saved.

## Instructions for end user

- You can generate the first required action related to the user story "adding items to item inventory" by pressing "m" when an item is close enough to the player
- You can generate the second required action related to the user story "adding achievements to list of achievements" by completing various achievements
- You can locate my visual component by looking at the item panel, where all items are displayed
    - By clicking on items on the item panel,  you can turn on/off the abilities of those items
    - By hovering, you can see the description on the item's ability 
- You can optionally save AND load the state of my application by pressing "q", then using buttons for save/don't save/load

## Image citations
- Gloves:
https://spelunky.fyi/journal/items/pitchers-mitt/
- Player: https://www.deviantart.com/tag/spelunky?cursor=MTQwYWI2MjA9MTQmNTkwYWNhZDA9MjE0Jjc4MDA5OTgyJTVCMCU1RD01NDUyODMyNTEmNzgwMDk5ODIlNUIxJTVEPTU4OTkxMDc0OSY3ODAwOTk4MiU1QjIlNUQ9ODE3NjIzMjgwJjc4MDA5OTgyJTVCMyU1RD01MDkyMjEwMjQmNzgwMDk5ODIlNUI0JTVEPTcwMzU1NTU2MA
- Sword: https://pngimg.com/image/5525

## Phase 4: Task 2
Sat Mar 29 19:04:21 PDT 2025
Added achievement to list of player's achievements: You beat the tutorial!
Sat Mar 29 19:04:23 PDT 2025
Added achievement to list of player's achievements: You jumped once!
Sat Mar 29 19:04:25 PDT 2025
Added item to player inventory of items: Sword
Sat Mar 29 19:04:26 PDT 2025
Enabled: Sword
Sat Mar 29 19:04:26 PDT 2025
Disabled: Sword
Sat Mar 29 19:04:27 PDT 2025
Enabled: Sword
Sat Mar 29 19:04:27 PDT 2025
Disabled: Sword
Sat Mar 29 19:04:30 PDT 2025
Added item to player inventory of items: Gloves
Sat Mar 29 19:04:30 PDT 2025
Enabled: Gloves
Sat Mar 29 19:04:32 PDT 2025
Enabled: Sword
Sat Mar 29 19:04:32 PDT 2025
Disabled: Sword
Sat Mar 29 19:04:33 PDT 2025
Disabled: Gloves
Sat Mar 29 19:04:33 PDT 2025
Enabled: Gloves
Sat Mar 29 19:04:34 PDT 2025
Enabled: Sword

## Phase 4: Task 3

If I had more time, I would have used a singleton design pattern for game; 
In my UI part, I had to associate game with so many different panels every 
time and as it showed in the UML diagram, it was not ideal.

Another improvement that I could have made was instead of defining a 
"containsAchievement" or "containsItem" method for game or player,

I simply could have used instanceof to see whether the list contains 
an instance of an achievement or an item. Perhaps overriding equals.

I also believe a separate main class is somewhat unnecessary; if I run the spelunker class
the application runs just as fine.

Additionally, there were duplication I could remove at places, such as isJumpOnce 
and isBeatTutorial which coud be abstracted

I feel that there were unnecessary amount of fields for my ui classes, I could have had 
everything refer to controls and use getters in the control class for game, player, etc.,

