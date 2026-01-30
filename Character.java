public class Character {
    private int health;
    private int stamina;
    private int maxHealth;
    private int maxStamina;

    public Character() {
        this.maxHealth = 100;
        this.maxStamina = 50;
        this.health = this.maxHealth;
        this.stamina = this.maxStamina;
        System.out.println("Character created with " + health + " health and " + stamina + " stamina.");
    }

    public int getHealth() {
        return health;
    }

    public int getStamina() {
        return stamina;
    }

    public void swingSword() {
        stamina -= 10;
        System.out.println("Character swings the sword. Stamina is now " + stamina + ".");

        if (stamina == 0) {
            System.out.println("Your character needs to cool down.");
        }
    }

    public void takeDamage(int damageAmount) {
        health -= damageAmount;

        if (health < 0) {
            health = 0;
        }

        System.out.println("Character takes " + damageAmount + " damage. Health is now " + health + ".");

        if (health == 0) {
            System.out.println("Character is dead.");
        }

    }

    public void rest() {
        this.health = maxHealth;
        this.stamina = maxStamina;
        System.out.println("Character has rested. Health and stamina restored to maximum.");
    }
}
