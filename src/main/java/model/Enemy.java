package model;

public class Enemy extends Combatant
{
    public Enemy(String name, int maxHealth, int baseDamage)
    {
        super(name, maxHealth, baseDamage);
    }

    @Override
    public int attack()
    {
        System.out.println("\nThe enemy " + getName() + " attacks and deals " + getBase_damage() + " points of damage!");
        return getBase_damage();
    }
}
