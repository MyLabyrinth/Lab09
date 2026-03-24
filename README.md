# Lab 10

## Recap: Lab (Github) Workflow 📄 - How to Work on Labs

Follow these steps for every lab carefully to access, complete, and submit your assignment.

1.  **Accept the Assignment**
    - Open the Lab Assignment Link the professor provided.
    - Click **"Accept the assignment"**. This will create your personal assignment repository on GitHub under the `CS122-OOP-Spring-2026` organization.
    - You'll be taken to your repository page. Verify that the URL looks like `github.com/CS122-OOP-Spring-2026/lab-number-yourusername`.

2.  **Clone the Repository to Your Computer**
    - On your repository page, click the blue **`<> Code`** button and **copy the repository URL**.

    > ⚠️ **Heads up!** The **"Open with GitHub Desktop"** button in the browser doesn't always work — it may do nothing or throw an error. **Use the steps below instead**, which clone from directly inside the GitHub Desktop app. This is the more reliable method.

    **Clone from inside GitHub Desktop (recommended):**
    - Open **GitHub Desktop** on your computer.
    - In the top menu, click **File → Clone Repository...**
    - Click the **"URL"** tab.
    - Paste the repository URL you copied from GitHub.
    - Choose a preferred local folder on your computer to save the project.
    - Click **"Clone"**.

    - If asked "How are you planning on using this fork?", select **"For my own purpose"** and continue.

3.  **Open in VS Code and Start Coding**
    - In GitHub Desktop, ensure the "Current repository" is the one for this lab.
    - Click the **"Open in Visual Studio Code"** button.
    - VS Code will open the project folder. You can now begin writing your solutions in the `Lab10.java` file.

4.  **Save and Submit Your Work**
    - **Commit (Save) Changes**: As you work, save your file in VS Code (`Ctrl+S` or `Cmd+S`). To record your progress, go to the **Source Control** tab (the fork icon) on the left sidebar in VS Code. Type a descriptive message in the message box (e.g., "Finished Task 1 and 2") and click **"Commit"**. You must enter a message.
    - **Push (Submit) to GitHub**: When you are finished with the lab or want to back up your work, go back to GitHub Desktop. Click the **"Push origin"** button at the top of the window. This sends your committed changes from your computer to your GitHub repository online.

5.  **Verify Your Submission**
    - After you push, you can click **"View on GitHub"** in GitHub Desktop to open your repository in the browser.
    - On the GitHub website, make sure you are viewing the `main` branch and confirm that all of your latest code is visible.

---

## Lab 10 Tasks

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

_Do the math — the really, really big math_

## Task 2: Galactic Bank

**Topics Covered:** Packages (java.math — BigInteger & BigDecimal)

**What This Task Practices:** You'll import and use `java.math` to handle numbers that are way too large or too precise for regular `int` and `double`. You'll practice constructing BigInteger and BigDecimal objects, calling their arithmetic methods, and comparing values — exactly like financial or scientific applications do in the real world!

You will work entirely in Main.

### Required Imports (add these at the top)

```java
import java.math.BigInteger;
import java.math.BigDecimal;
```

### Main

**Part 1: BigInteger — Galaxy-Scale Population**

- Print `"--- Galactic Population Calculator ---"`
- Create two `BigInteger` values representing the populations of two planets:
  - `BigInteger planet1 = new BigInteger("9876543210987654321");`
  - `BigInteger planet2 = new BigInteger("1234567890123456789");`
- Print `"Planet 1 population: "` + `planet1`
- Print `"Planet 2 population: "` + `planet2`
- Use `.add()` to calculate the total combined population and store it in a `BigInteger` called `totalPopulation`
- Print `"Combined population: "` + `totalPopulation`

**Part 2: BigDecimal — Precise Fuel Cost**

- Print `"\n--- Fuel Cost Calculator ---"`
- Create two `BigDecimal` values:
  - `BigDecimal fuelPricePerLiter = new BigDecimal("3.141592653589793");`
  - `BigDecimal litersNeeded = new BigDecimal("9999999.99");`
- Print `"Fuel price per liter: $"` + `fuelPricePerLiter`
- Print `"Liters needed: "` + `litersNeeded`
- Use `.multiply()` to calculate total fuel cost and store it in a `BigDecimal` called `totalCost`
- Print `"Total fuel cost: $"` + `totalCost`

**Part 3: BigInteger Comparison**

- Print `"\n--- Population Comparison ---"`
- Use `planet1.compareTo(planet2)` to compare the two populations:
  - If result is positive: print `"Planet 1 has a larger population."`
  - If result is negative: print `"Planet 2 has a larger population."`
  - If result is zero: print `"Both planets have equal populations."`

**Part 4: BigDecimal Arithmetic**

- Print `"\n--- Budget Report ---"`
- Create a `BigDecimal` called `budget` with value `"50000000.00"`
- Use `.subtract()` to calculate how much budget remains after the fuel cost: `budget.subtract(totalCost)`
- Store the result in a `BigDecimal` called `remainingBudget`
- Print `"Starting budget: $"` + `budget`
- Print `"Remaining after fuel: $"` + `remainingBudget`

### Example Output

```
--- Galactic Population Calculator ---
Planet 1 population: 9876543210987654321
Planet 2 population: 1234567890123456789
Combined population: 11111111101111111110

--- Fuel Cost Calculator ---
Fuel price per liter: $3.141592653589793
Liters needed: 9999999.99
Total fuel cost: $31415926.504486176410007

--- Population Comparison ---
Planet 1 has a larger population.

--- Budget Report ---
Starting budget: $50000000.00
Remaining after fuel: $18584073.495513823589993
```

---

## Key Concepts Practiced:

- **POJOs**: Private fields, public getters/setters, default constructor, encapsulation
- **Wrapper Classes**: Integer and Double types, Integer.parseInt(), compareTo() method, MAX_VALUE static field
- **Packages**: Importing from java.math (BigInteger, BigDecimal), using arithmetic methods (add, subtract, multiply), compareTo() on big number types

---

## Need Help?

Ask me for help! I'm literally in the same room as you!

## Finished?

When you are done with the labs (finished and committed on GitHub properly), call me over and show me. Tell me your name and I'll mark you as done!
