import java.util.*;

public class PotionCrafter {
    static void greeting() {
        System.out.println("\nWelcome to Potions Crafter!");
        System.out.println("For this game, you will select two ingredients to craft. Once combined, they will make a potion! You can add that potion to your recipe book after it is created. Careful though, some potions might have weird effects! Craft until you run out of ingredients, search for ingredients, and try to discover all of the potions. Good luck!");
    }
    static void displayOptions() {
        System.out.println("\nSelect an option:");
        System.out.println("1. Craft something");
        System.out.println("2. Display your crafted potions");
        System.out.println("3. Quit Game");
    }
    static void displayNoPotion() {
        String[] lossMessages = {"Your cauldron exploded!", "Gary turned into a frog. Oops.", "Your thumb turned purple!", "You get a call from your ex. They want to get back together.", "You suddenly crave mac and cheese.", "Oh no! You were cursed with bad luck for... 3 minutes.", "You also dropped your phone in there. Aaaaand... it disintegrated."};

        System.out.println("\nYour potion was unsuccessful.");
        
        Random random = new Random();
        int randomIndex = random.nextInt(lossMessages.length);
        System.out.println(lossMessages[randomIndex]);
    }
    public static void main(String[] args) {
        Player player = new Player("Apprentice");
        Scanner scanner = new Scanner(System.in);

        // Possible Crafting
        HashMap<String, Potion> recipes = new HashMap<>();
        recipes.put("frog leg + moon dust", new Potion("Invisibility Elixir", "Makes you vanish!", "Rare"));
        recipes.put("frog leg + rose petals", new Potion("Love-Sick Tonic", "Makes you uncontrollably flirty for 10 minutes.", "Common"));
        recipes.put("moon dust + rose petals", new Potion("Dreamweaver Mist", "Pulls you into a pleasant daydream for 30 seconds.", "Uncommon"));
        recipes.put("moon dust + dragon scale", new Potion("Lunar Flames Elixir", "Creates soft blue fire that doesn't burn you.", "Epic"));
        recipes.put("dragon scale + bat wing", new Potion("Draconic Flight Infusion", "Gives you tiny temporary wings. They do NOTHING but look cool.", "Epic"));
        recipes.put("bat wing + moon dust", new Potion("Shadow Drift Philter", "You leave a smoky trail when you walk.", "Uncommon"));
        recipes.put("crystal shard + frog leg", new Potion("Glowing Amphibian Brew", "Makes your skin glow neon green. You're a rave frog now.", "Uncommon"));
        recipes.put("crystal shard + moon dust", new Potion("Starlight Cocktail", "Surrounds you with sparkles for dramatic effect only.", "Rare"));

        // Array with Ingredients
        String[] ingredients = {"frog leg", "moon dust", "rose petals", "dragon scale", "bat wing", "crystal shard"};

        System.out.println();
        greeting();

        boolean isPlaying = true;

        // Game loop -- while playing
        while(isPlaying) {
            displayOptions();
            int choice = Integer.parseInt(scanner.nextLine());

            if (choice == 1) {
                // Craft Something
                System.out.println("\nSelect 2 ingredients:");

                // show all ingredients
                for (int i = 0; i < ingredients.length; i++) {
                    System.out.println((i + 1) + ". " + ingredients[i]);
                }

                // select first ingredient
                System.out.println("\nSelect your first ingredient:");
                int firstIngredient = Integer.parseInt(scanner.nextLine()) - 1;
                // select second ingredient
                System.out.println("Select your second ingredient:");
                int secondIngredient = Integer.parseInt(scanner.nextLine()) - 1;

                // find if there's a potion with both ingredients (make it so order doesn't matter)
                String combinedIngredients = ingredients[firstIngredient] + " + " + ingredients[secondIngredient];
                String combinedIngredients2 = ingredients[secondIngredient] + " + " + ingredients[firstIngredient];
                if (recipes.containsKey(combinedIngredients) || recipes.containsKey(combinedIngredients2)) {
                    // add that potion to the inventory if its there
                    Potion p = recipes.getOrDefault(combinedIngredients, recipes.get(combinedIngredients2));
                    player.addPotion(p);
                } else {
                    // if no potion, trigger random event (cauldron explodes, your ex calls you, a toad named Gerald says hi)
                    displayNoPotion();
                }
                
            } else if (choice == 2) {
                // Display Player Inventory
                System.out.println("\nThe potions you've crafted are:");
                player.showInventory();
            } else if (choice == 3) {
                // Quit
                isPlaying = false;
            } else {
                System.out.println("\nPlease select a valid option. Just put the number and click enter.");
            }
        }

        if (player.inventory.isEmpty()) {
            System.out.println("\nThanks for playing!");
        } else {
            System.out.println("\nThanks for playing! Here are the potions you've crafted:");
            player.showInventory();
        }
        scanner.close();
    }
}
