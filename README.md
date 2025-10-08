# Lab 09

## Recap: Lab (Github) Workflow 📄 - How to Work on Labs

Follow these steps for every lab carefully to access, complete, and submit your assignment.

1.  **Accept the Assignment**

    - Open the Lab Assignment Link the professor provided.
    - Click **"Accept the assignment"**. This will create your personal assignment repository on GitHub under the `OOP-Fall-2025` organization.
    - You'll be taken to your repository page. Verify that the URL looks like `github.com/OOP-Fall-2025/lab-number-yourusername`.

2.  **Clone the Repository to Your Computer**

    - On your repository page, click the blue **`<> Code`** button.
    - In the dropdown menu, choose **"Open with GitHub Desktop"**.
    - GitHub Desktop will launch. Choose a preferred local folder on your computer to save the project and click **"Clone"**.
    - If asked "How are you planning on using this fork?", select **"For my own purpose"** and continue.

3.  **Open in VS Code and Start Coding**

    - In GitHub Desktop, ensure the "Current repository" is the one for this lab.
    - Click the **"Open in Visual Studio Code"** button.
    - VS Code will open the project folder. You can now begin writing your solutions in the `Lab09.java` file.

4.  **Save and Submit Your Work**

    - **Commit (Save) Changes**: As you work, save your file in VS Code (`Ctrl+S` or `Cmd+S`). To record your progress, go to the **Source Control** tab (the fork icon) on the left sidebar in VS Code. Type a descriptive message in the message box (e.g., "Finished Task 1 and 2") and click **"Commit"**. You must enter a message.
    - **Push (Submit) to GitHub**: When you are finished with the lab or want to back up your work, go back to GitHub Desktop. Click the **"Push origin"** button at the top of the window. This sends your committed changes from your computer to your GitHub repository online.

5.  **Verify Your Submission**
    - After you push, you can click **"View on GitHub"** in GitHub Desktop to open your repository in the browser.
    - On the GitHub website, make sure you are viewing the `main` branch and confirm that all of your latest code is visible.

---

## Lab 09 Tasks

### Data Structures & Organization

_Organizing data like a pro_

## Task 1: Loot Box Legendary

**Topics Covered:** POJOs (Plain Old Java Objects) & Wrapper Classes

**What This Task Practices:** You'll create a proper POJO to store video game item data with private fields, public getters/setters, and a default constructor. You'll also use wrapper class features like parsing strings, comparing values, and accessing static fields—just like real game inventories work!

You will create 1 POJO class and use it in Main.

### GameItem (POJO Class)

- Create a **public** class called `GameItem`
- **Private properties**:
  - `name` (String) - The item's name
  - `rarity` (String) - Common, Rare, Epic, Legendary
  - `powerLevel` (Integer) - Use wrapper class Integer
  - `price` (Double) - Use wrapper class Double
- **Default Constructor**: Initialize to `"Unknown"`, `"Common"`, `null`, and `0.0`
- **Public Getters**: Create getter methods for all 4 properties
  - `getName()`, `getRarity()`, `getPowerLevel()`, `getPrice()`
- **Public Setters**: Create setter methods for all 4 properties
  - `setName(String name)`, `setRarity(String rarity)`, `setPowerLevel(Integer powerLevel)`, `setPrice(Double price)`
- **Public Method**: `display()` - Prints item information in this format:
  ```
  [name] | [rarity] | Power: [powerLevel] | $[price]
  ```

### Main

**Part 1: POJO with Default Values**

- Create a GameItem object
- Print the item using `display()` (shows default values)

**Part 2: Set Item Properties with Setters**

- Ask the user for: item name, rarity
- Ask for power level as a **String**: "Enter power level:"
- Use `Integer.parseInt()` to convert the string to int, then set using setter
- Ask for price (double) and set using setter
- Print the item again using `display()` (shows updated values)

**Part 3: Wrapper Class Comparisons**

- Print `"\n--- Power Level Check ---"`
- Create an Integer for legendary threshold: `Integer legendary = 5000;`
- Use `item.getPowerLevel().compareTo(legendary)` to compare
  - If result is negative: print `"This item is below legendary power."`
  - If result is zero: print `"This item is at legendary threshold!"`
  - If result is positive: print `"This item has legendary power!"`

**Part 4: Wrapper Class Static Fields**

- Print `"\n--- System Limits ---"`
- Print `"Max Integer Power: "` + `Integer.MAX_VALUE`
- Print `"Max Double Price: "` + `Double.MAX_VALUE`

### Example Output

```
Unknown | Common | Power: null | $0.0

Item Name: Dragonbane Sword

Rarity: Legendary

Enter power level: 9000

Price: 499.99

Dragonbane Sword | Legendary | Power: 9000 | $499.99

--- Power Level Check ---
This item has legendary power!

--- System Limits ---
Max Integer Power: 2147483647
Max Double Price: 1.7976931348623157E308
```

---

**(There's more...)**

_Organize your collection_

## Task 2: Playlist Power Hour

**Topics Covered:** Packages (java.util, java.time, java.util.logging, java.security)

**What This Task Practices:** You'll import and use multiple packages to create a music playlist manager with ArrayLists, date/time handling, logging, and random selection—showing how Java's built-in packages make complex tasks simple!

You will work entirely in Main, but use multiple packages.

### Required Imports (add these at the top)

```java
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.security.SecureRandom;
```

### Main

**Part 1: Create and Display Playlist with java.util.ArrayList**

- Create an `ArrayList<String>` called `playlist`
- Ask the user how many songs they want to add
- Loop and ask for each song name, add to playlist using `.add()`
- Print `"--- Your Playlist ---"`
- Loop through playlist and print each song with its index number (1, 2, 3, etc.)

**Part 2: Timestamp with java.time**

- Print `"\n--- Playlist Timestamp ---"`
- Create a `LocalDateTime` object: `LocalDateTime currentTime = LocalDateTime.now();`
- Create a `DateTimeFormatter`: `DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");`
- Format and print: `"Created at: "` + `currentTime.format(formatter)`

**Part 3: Logging with java.util.logging**

- Print `"\n--- Activity Log ---"`
- Create a Logger: `Logger logger = Logger.getLogger("PlaylistLogger");`
- Log an info message: `logger.log(Level.INFO, "Playlist created with " + playlist.size() + " songs");`
- Log a warning: `logger.log(Level.WARNING, "Remember to save your playlist!");`

**Part 4: Random Song Picker with java.security.SecureRandom**

- Print `"\n--- Random Song Pick ---"`
- Create a `SecureRandom` object: `SecureRandom random = new SecureRandom();`
- Generate a random index: `int randomIndex = random.nextInt(playlist.size());`
- Print `"Now playing: "` + the song at randomIndex

### Example Output

```
How many songs? 4

Song 1: Bohemian Rhapsody

Song 2: Stairway to Heaven

Song 3: Hotel California

Song 4: Sweet Child O' Mine

--- Your Playlist ---
1. Bohemian Rhapsody
2. Stairway to Heaven
3. Hotel California
4. Sweet Child O' Mine

--- Playlist Timestamp ---
Created at: 2025-10-08 14:30:22

--- Activity Log ---
Oct 08, 2025 2:30:22 PM Main main
INFO: Playlist created with 4 songs
Oct 08, 2025 2:30:22 PM Main main
WARNING: Remember to save your playlist!

--- Random Song Pick ---
Now playing: Hotel California
```

---

## Key Concepts Practiced:

- **POJOs**: Private fields, public getters/setters, default constructor, encapsulation
- **Wrapper Classes**: Integer and Double types, Integer.parseInt(), compareTo() method, MAX_VALUE static field
- **Packages**: Importing from java.util (ArrayList, Scanner), java.time (LocalDateTime, DateTimeFormatter), java.util.logging (Logger, Level), java.security (SecureRandom)

---

## Need Help?

Ask me for help! I'm literally in the same room as you!

## Finished?

When you are done with the labs (finished and committed on GitHub properly), call me over and show me. Tell me your name and I'll mark you as done!
