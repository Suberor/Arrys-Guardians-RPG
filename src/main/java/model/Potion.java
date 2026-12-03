package model;

public abstract class Potion extends Item
{
    private String type;
    private int restored_amount;

    public Potion(boolean isConsumable, boolean isEquippable, boolean isKeyItem, String name, String type, int restored_amount)
    {
        super(isConsumable, isEquippable, isKeyItem, name);
        this.type = type;
        this.restored_amount = restored_amount;
    }

    public void setType(String type)
    {
        this.type = type;
    }

    public String getType()
    {
        return type;
    }

    public void setRestored_amount(int ra)
    {
        this.restored_amount = ra;
    }

    public int getRestored_amount()
    {
        return restored_amount;
    }
}
