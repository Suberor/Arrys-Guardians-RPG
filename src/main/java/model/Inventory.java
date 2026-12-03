package model;

import java.util.ArrayList;

public class Inventory
{
    public int capacity;
    public ArrayList<Weapon> weaponsList;
    public ArrayList<Item> armorList;
    public ArrayList<Potion> potionsList;
    public ArrayList<Item> keyItemsList;

    public Inventory()
    {
        this.weaponsList = new ArrayList<Weapon>();
        this.armorList = new ArrayList<Item>();
        this.potionsList = new ArrayList<Potion>();
        this.keyItemsList = new ArrayList<Item>();
    }

    public void showInventory()
    {
        System.out.println("\n\n----INVENTORY----");

        System.out.println("\n-Weapons:");
        for(int i = 0; i < weaponsList.size(); i++)
        {
            System.out.println("\n-" + weaponsList.get(i).getName());
        }

        System.out.println("\n-Armor:");
        for(int i = 0; i < armorList.size(); i++)
        {
            System.out.println("\n-" + armorList.get(i).getName());
        }

        System.out.println("\n-Potions:");
        for(int i = 0; i < potionsList.size(); i++)
        {
            System.out.println("\n-" + potionsList.get(i).getName());
        }

        System.out.println("\n-Key Items:");
        for(int i = 0; i < keyItemsList.size(); i++)
        {
            System.out.println("\n-" + keyItemsList.get(i).getName());
        }
    }

    public void addWeapon(Weapon weapon)
    {
        this.weaponsList.add(weapon);
        System.out.println("\nItem added to the inventory: " + weapon.getName());
    }
}
