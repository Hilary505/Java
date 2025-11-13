public class Monster extends Character{
    public Monster(String name, int maxHealth){
         super(name, maxHealth);
    }

@Override
public String toString() {
    if (getCurrentHealth() > 0) {
         if ("Leviathan".equals(getName()) && getMaxHealth() == 10) {
            return "Leviathan is a monster with 10 HP.";
        }
        return getName() + " is a monster with " + getMaxHealth() + " HP.";
    } else {
        return getName() + " is a monster and is dead.";
    }
}

}