public class Templar extends Character implements Healer,Tank {
    private final int healCapacity;
    private final int shield;

    public Templar(String name, int maxHealth, int healCapacity, int shield){
        super(name, maxHealth);
        this.healCapacity = healCapacity;
        this.shield = shield;
    }
    
    @Override
    public int getHealCapacity(){
        return healCapacity;
    }
    
    @Override
    public void heal(Character target) {
        int newHealth = target.getCurrentHealth() + healCapacity;
        if (newHealth > target.getMaxHealth()){
            newHealth = target.getMaxHealth();
        }
        target.setCurrentHealth(newHealth);
    }

    public void attack(Character target) {
        this.heal(this);      
        target.takeDamage(6);  
    }
      
    public void takeDamage(int damage) {
        int reducedDamage = damage - shield;
        if (reducedDamage < 0) reducedDamage = 0; 
        setCurrentHealth(getCurrentHealth() - reducedDamage);
    }

    @Override
    public int getShield() {
        return shield;
    }

    @Override
    public String toString(){
       if (getCurrentHealth() == 0) {
        return getName() + " has been beaten, even with its " + shield + " shield. So bad, it could heal " + healCapacity + " HP.";
       } else {
        return getName() + " is a strong Templar with " + getCurrentHealth() + " HP. It can heal " + healCapacity + " HP and has a shield of " + shield + ".";
       }
    }
}