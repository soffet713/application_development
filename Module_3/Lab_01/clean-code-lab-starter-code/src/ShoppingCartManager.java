import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Add a class-level Javadoc comment elaborating on the purpose of the ShoppingCartManager class

/**
 * The ShoppingCartManager class provides functionality to manage a shopping cart,
 * including adding, removing, and displaying items.
 */
public class ShoppingCartManager {

    // Refactor and rename cart to cartItems
    private final List<Map<String, Object>> cartItems;

    // Refactor and rename total to totalAmount
    private int totalAmount;

    public ShoppingCartManager() {
        this.cartItems = new ArrayList<>();
        this.totalAmount = 0;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    // Add a method-level Javadoc comment for the addItem method

    /**
     * Adds an item to the shopping cart.
     * @param itemName - the name of the item to be added
     * @param price - price the price of the item to be added
     */
    public void addItem(String itemName, int price) {

        // Refactor and rename i to itemDetails
        // Replace the HashMap creation with a call to the createItem method
        Map<String, Object> itemDetails = createItem(itemName, price);

        // Comment out the following two lines adding the item name and price to the HashMap
        //itemDetails.put("itemName", itemName);
        //itemDetails.put("price", price);

        // Add the item to the cart
        cartItems.add(itemDetails);

        // Add the price to the total
        totalAmount += price;
    }

    // Add a method-level Javadoc comment for the removeItem method

    /**
     * Removes an item from the shopping cart by name.
     * @param item - the name of the item to be removed
     */
    public void removeItem(String item) {

        // Comment out the enhanced for loop
        /*
        for (Map<String, Object> cartItem : cartItems) {
            // If the item is found
            if (cartItem.get("itemName").equals(item)) {
                // Subtract the price from the total
                totalAmount -= (int) cartItem.get("price");
                // Remove the item from the cart
                cartItems.remove(cartItem);
                // Exit the loop
                break;
            }
        }
        */

        // Call the findItemByName method with the item name as an argument, and store the result in a variable named itemToRemove
        Map<String, Object> itemToRemove = findItemByName(item);
        // Check if the itemToRemove is not null

        // Inside the if block
        // Subtract the price from the totalAmount

        // Remove the itemToRemove from the cartItems list
        if (item != null) {
            totalAmount -= (int) itemToRemove.get("price");
            cartItems.remove(itemToRemove);
        }

    }

    // Add a method-level Javadoc comment for the displayCart method

    // Refactor and rename printCart to displayCart

    /**
     * Displays the items in the shopping cart along with the total amount.
     */
    public void displayCart() {
        System.out.println("Items in cart:");
        // Iterate through the cart
        for (Map<String, Object> cartItem : cartItems) {
            // Print the item name and price
            System.out.println(cartItem.get("itemName") + " - $" + cartItem.get("price"));
        }
        // Print the total
        System.out.println("Total: $" + totalAmount);
    }

    // Add a method-level Javadoc comment for the createItem method

    // Define a private method named createItem with two arguments:
    //  a. name (type String): representing the item name
    //  b. price (type int): representing the item price
    //  c. The return type of the method must be Map<String, Object>

    /**
     * Creates a new item with the given name and price.
     * @param name - the name of the item
     * @param price - the price of the item
     * @return - a Map representing the item
     */
    private Map<String, Object> createItem(String name, int price) {
        HashMap<String, Object> newItem = new HashMap<>();
        newItem.put("itemName", name);
        newItem.put("price", price);
        return newItem;
    }

    // Inside the createItem method
    // Create a new HashMap<String, Object> named newItem to represent the newly created item

    // Add the item name and price to the newItem HashMap with “itemName” and “price” as keys, using the put method

    // Return the newItem HashMap


    // Add a method-level Javadoc comment for the findItemByName method

    // Define a private method named findItemByName with one argument:
    //  a. name (type String): representing the item name
    //  b. The return type of the method must be Map<String, Object>

    /**
     * Finds an item in the cartItems list by name.
     * @param name - the name of the item to find
     * @return - the item map if found, null otherwise
     */
    private Map<String, Object> findItemByName(String name) {
        for (Map<String, Object> cartItem : cartItems) {
            if (cartItem.get("itemName").equals(name)) {
                return cartItem;
            }
        }
        return null;
    }

    // Inside the findItemByName method
    // Iterate through the cartItems list using the enhanced for loop

    // Inside the enhanced for loop
    // Check if the item name matches the given name

    // Inside the if block
    // Return the item map if the name matches

    // Return null if the item is not found
}