public class Monster extends Character {

    // Constructor with same parameters as Character
    public Monster(String name, int maxHealth) {
        super(name, maxHealth);
    }
    
    public void attack(Character target) {
        target.takeDamage(7);
    }
   @Override
    public void takeDamage(int damage) {
    int actualDamage = (int)(damage * 0.8);
    if (actualDamage > getCurrentHealth()) {
        actualDamage = getCurrentHealth();
    }
    setCurrentHealth(getCurrentHealth() - actualDamage);
    }

    // Override toString to show monster-specific format
    @Override
    public String toString() {
        if (getCurrentHealth() > 0) {
            return getName() + " is a monster with " + getCurrentHealth() + " HP";
        } else {
            return getName() + " is a monster and is dead";
        }
    }
}
