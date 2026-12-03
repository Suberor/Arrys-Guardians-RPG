package model;

import java.util.HashMap;
import java.util.Map;

public class Player extends Combatant
{
    public Inventory inventory;
    public Map<String, Item> equipment;

    public Player(String name, int max_health, int base_damage)
    {
        super(name, max_health, base_damage);
        this.inventory = new Inventory();
        this.equipment = new HashMap<>();
    }

    @Override
    public int attack()
    {
        int damage_dealt = getBase_damage() + equipment.get("weapon").getAttackBonus();

        System.out.println("\n" + getName() + " attacks and deals " + damage_dealt);
        return damage_dealt;
    }

    public void heal(int healed_amount)
    {
        if(current_health + healed_amount > max_health)
        {
            current_health = max_health;
        }
        else
        {
            current_health += healed_amount;
        }
    }

    public void equipWeapon(Weapon weapon)
    {
        equipment.put("weapon", weapon);
        System.out.println("\nEquipped " + weapon.getName());
    }

}
