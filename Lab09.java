// ============================================
// TASK 2: PACKAGES - Import required packages here
// TODO: Import ArrayList from java.util
// TODO: Import Scanner from java.util
// TODO: Import LocalDateTime from java.time
// TODO: Import DateTimeFormatter from java.time.format
// TODO: Import Logger from java.util.logging
// TODO: Import Level from java.util.logging
// TODO: Import SecureRandom from java.security
// ============================================



// Main class - entry point of the program
public class Lab09 {
    
    public static void main(String[] args) {
        
        // Create Scanner for user input
        // TODO: Create a Scanner object to read from System.in
        
        
        // ============================================
        // TASK 1: POJO & WRAPPER CLASSES
        // ============================================
        
        System.out.println("=== TASK 1: Loot Box Legendary ===\n");
        
        // PART 1: POJO with Default Values
        // TODO: Create a GameItem object
        
        
        // TODO: Call display() to show default values
        
        
        System.out.println(); // Blank line for formatting
        
        // PART 2: Set Item Properties with Setters
        // TODO: Ask user for item name
        System.out.print("Item Name: ");
        // TODO: Read the item name and set it using setter
        
        
        System.out.print("\nRarity: ");
        // TODO: Read rarity and set it using setter
        
        
        // WRAPPER CLASS: Using Integer.parseInt() to convert String to int
        System.out.print("\nEnter power level: ");
        // TODO: Read power level as a STRING
        
        // TODO: Use Integer.parseInt() to convert string to int
        
        // TODO: Set the power level using setter (autoboxing will convert int to Integer)
        
        
        System.out.print("\nPrice: ");
        // TODO: Read price as double and set using setter
        
        
        System.out.println(); // Blank line
        
        // TODO: Call display() again to show updated values
        
        
        // PART 3: Wrapper Class Comparisons
        System.out.println("\n--- Power Level Check ---");
        
        // TODO: Create an Integer variable for legendary threshold = 5000
        
        
        // WRAPPER CLASS: Using compareTo() method
        // TODO: Use item.getPowerLevel().compareTo(legendary) and store result
        
        
        // TODO: Use if-else to check the comparison result
        // If negative: print "This item is below legendary power."
        // If zero: print "This item is at legendary threshold!"
        // If positive: print "This item has legendary power!"
        
        
        
        
        
        
        
        // PART 4: Wrapper Class Static Fields
        System.out.println("\n--- System Limits ---");
        
        // WRAPPER CLASS: Accessing static fields
        // TODO: Print "Max Integer Power: " + Integer.MAX_VALUE
        
        
        // TODO: Print "Max Double Price: " + Double.MAX_VALUE
        
        
        System.out.println("\n\n"); // Spacing between tasks
        
        
        // ============================================
        // TASK 2: PACKAGES - Playlist Power Hour
        // ============================================
        
        System.out.println("=== TASK 2: Playlist Power Hour ===\n");
        
        // PART 1: Create and Display Playlist with java.util.ArrayList
        // TODO: Create an ArrayList<String> called playlist
        
        
        System.out.print("How many songs? ");
        // TODO: Read the number of songs
        
        // TODO: Clear the scanner buffer
        
        
        // TODO: Loop to ask for each song and add to playlist
        // Use .add() method to add songs to ArrayList
        
        
        
        
        
        
        // TODO: Print "--- Your Playlist ---"
        
        
        // TODO: Loop through playlist and print each song with index (1, 2, 3...)
        // Hint: Use a for loop with i starting at 0, print (i+1) for numbering
        
        
        
        
        
        // PART 2: Timestamp with java.time
        System.out.println("\n--- Playlist Timestamp ---");
        
        // TODO: Create a LocalDateTime object using LocalDateTime.now()
        
        
        // TODO: Create a DateTimeFormatter with pattern "yyyy-MM-dd HH:mm:ss"
        
        
        // TODO: Format the current time and print "Created at: " + formatted time
        
        
        
        // PART 3: Logging with java.util.logging
        System.out.println("\n--- Activity Log ---");
        
        // TODO: Create a Logger with name "PlaylistLogger"
        
        
        // TODO: Log an INFO message: "Playlist created with X songs"
        // Use playlist.size() to get the number of songs
        
        
        // TODO: Log a WARNING message: "Remember to save your playlist!"
        
        
        
        // PART 4: Random Song Picker with java.security.SecureRandom
        System.out.println("\n--- Random Song Pick ---");
        
        // TODO: Create a SecureRandom object
        
        
        // TODO: Generate a random index between 0 and playlist.size()
        // Hint: use random.nextInt(playlist.size())
        
        
        // TODO: Print "Now playing: " + the song at the random index
        
        
        
        // TODO: Close the scanner
        
    }
}


// ============================================
// TASK 1: GameItem POJO Class
// ============================================

// TODO: Create a class called GameItem
class GameItem {
    
    // ============================================
    // POJO: Private Fields (Encapsulation)
    // ============================================
    
    // TODO: Create PRIVATE String property called name
    
    
    // TODO: Create PRIVATE String property called rarity
    
    
    // TODO: Create PRIVATE Integer property called powerLevel
    // Remember: Use Integer (wrapper class), not int (primitive)
    
    
    // TODO: Create PRIVATE Double property called price
    // Remember: Use Double (wrapper class), not double (primitive)
    
    
    // ============================================
    // POJO: Default Constructor
    // ============================================
    
    // TODO: Create a public constructor with no parameters
    // Initialize name to "Unknown"
    // Initialize rarity to "Common"
    // Initialize powerLevel to null
    // Initialize price to 0.0 (autoboxing will convert to Double)
    
    
    
    
    
    
    
    
    // ============================================
    // POJO: Public Getters (Accessors)
    // ============================================
    
    // TODO: Create public String getName() method
    // Return the name field
    
    
    
    
    
    // TODO: Create public String getRarity() method
    // Return the rarity field
    
    
    
    
    
    // TODO: Create public Integer getPowerLevel() method
    // Return the powerLevel field
    
    
    
    
    
    // TODO: Create public Double getPrice() method
    // Return the price field
    
    
    
    
    
    // ============================================
    // POJO: Public Setters (Mutators)
    // ============================================
    
    // TODO: Create public void setName(String name) method
    // Set this.name = name
    // Remember: use 'this' keyword to distinguish field from parameter
    
    
    
    
    
    // TODO: Create public void setRarity(String rarity) method
    // Set this.rarity = rarity
    
    
    
    
    
    // TODO: Create public void setPowerLevel(Integer powerLevel) method
    // Set this.powerLevel = powerLevel
    
    
    
    
    
    // TODO: Create public void setPrice(Double price) method
    // Set this.price = price
    
    
    
    
    
    // ============================================
    // POJO: Public Display Method
    // ============================================
    
    // TODO: Create public void display() method
    // Print in format: [name] | [rarity] | Power: [powerLevel] | $[price]
    // Example: Dragonbane Sword | Legendary | Power: 9000 | $499.99
    
    
    
    
}