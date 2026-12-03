package model;

public class Weapon extends Item
{
    private String type;
    private int damage;

    public Weapon(boolean isConsumable, boolean isEquippable, boolean isKeyItem, String name, String type, int damage)
    {
        super(isConsumable, isEquippable, isKeyItem, name);
        this.type = type;
        this.damage = damage;
    }

    public String getType()
    {
        return type;
    }

    public int getAttackBonus()
    {
        return damage;
    }
}
