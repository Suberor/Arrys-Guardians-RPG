package model;

public abstract class Combatant
{
    private String name;
    public int max_health;
    public int current_health;
    private int base_damage;

    public Combatant(String name, int maxHealth, int baseDamage)
    {
        this.name = name;
        this.max_health = maxHealth;
        this.base_damage = baseDamage;
        this.current_health = max_health;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMax_health(int max_health) {
        this.max_health = max_health;
    }

    public void takeDamage(int damage)
    {
        if(current_health - damage <= 0)
        {
            current_health = 0;
        }
        else
        {
            this.current_health -= damage;
        }
    }

    public void setBase_damage(int base_damage) {
        this.base_damage = base_damage;
    }

    public String getName() {
        return name;
    }

    public int getMax_health() {
        return max_health;
    }

    public int getBase_damage()
    {
        return base_damage;
    }

    public abstract int attack();

    public int showCurrentHealth()
    {
        return current_health;
    }
}
