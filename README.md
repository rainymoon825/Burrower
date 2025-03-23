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
- You can optionally save the state of my application by pressing "q", then "s" to save and "n" to not save
- You can reload the state of my application by pressing "l"

## TODO 3/22