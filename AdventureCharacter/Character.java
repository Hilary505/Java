public class Character {
    private final int maxHealth;
    private int currentHealth;
    private final String name;

    public int getMaxHealth(){
        return maxHealth;
    }

    public int getCurrentHealth() {
        return currentHealth;
    }

    public  String getName(){
        return name;
    }

    public Character(String name, int currentHealth, int maxHealth){
        this.name = name;
        this.maxHealth = maxHealth;
        this.currentHealth = Math.min(currentHealth, maxHealth);
    }


    public Character(String name, int maxHealth){
        this(name, maxHealth, maxHealth);
    }

    
    public void takeDamage(int amount) {
        currentHealth -= amount;
        if (currentHealth < 0) {
            currentHealth = 0;
        }
    }

    public void attack(Character target) {
        target.takeDamage(9);
    }

    @Override
    public String toString() {
        if (currentHealth == 0) {
            return name + " : KO";
        }
        return name + " : " + currentHealth + "/" + maxHealth;
    }
}