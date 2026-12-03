package model;

public class HealingPotion extends Potion
{
    public HealingPotion(boolean isConsumable, boolean isEquippable, boolean isKeyItem, String name, String type, int restored_amount) {
        super(isConsumable, isEquippable, isKeyItem, type, name, restored_amount);
    }

    @Override
    public String use(Player player)
    {
        player.heal(getRestored_amount());
        return("You drink the " + this.getName() + " and heal " + getRestored_amount() + "HP.");
    }
}
