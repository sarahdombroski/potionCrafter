import java.util.ArrayList;

public class Player {
    private String name;
    public ArrayList<Potion> inventory = new ArrayList<>(); // Potions they've crafted

    public Player(String name) {
        this.name = name;
    }

    public void addPotion(Potion potion) {
        inventory.add(potion);
        System.out.println("\n" + name + " added " + potionName(potion) + " to the inventory!");
        potion.displayEffect();
    }

    public void showInventory() {
        if (inventory.isEmpty()) {
            System.out.println("\nYou have no potions :( Try crafting some!");
        } else {
            for (Potion p : inventory) {
                p.describe();
            }
        }
    }

    private String potionName(Potion p) {
        return p == null ? "nothing" : p.toString();
    }
}
