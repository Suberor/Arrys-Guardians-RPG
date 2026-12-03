package model;

public abstract class Item
{
    private int id;
    private String name;
    private String description;
    boolean isConsumable;
    boolean isEquippable;
    boolean isKeyItem;

    public Item(boolean isConsumable, boolean isEquippable, boolean isKeyItem, String name)
    {
        this.isConsumable = isConsumable;
        this.isEquippable = isEquippable;
        this.isKeyItem = isKeyItem;
        this.name = name;
    }
    public String use(Player player)
    {
        return("\nNo podés usar " + name + " de esa forma.");
    }

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public String getDescription()
    {
        return description;
    }

    public int getAttackBonus()
    {
        return 0;
    }
    public int getDefenseBonus()
    {
        return 0;
    }
}
