public class Potion {
    private String name;
    private String effect;
    private String rarity;

    public Potion(String name, String effect, String rarity) {
        this.name = name;
        this.effect = effect;
        this.rarity = rarity;
    }

    public void describe() {
        System.out.println("Potion: " + name + ", Rarity: " + rarity + ", Effect: " + effect);
    }
    
    @Override
    public String toString() {
        return "a " + rarity + " " + name;
    }

    public void displayEffect() {
        System.out.println(effect);
    }
}
