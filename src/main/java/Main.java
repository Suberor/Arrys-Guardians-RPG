import model.Enemy;
import model.Player;
import model.Weapon;

public class Main
{
    public static void main(String[] args)
    {
        Player x = new Player("Adolin", 10, 4);
        Enemy y = new Enemy("Abidi the Monarch", 8, 3);
        String winner;

        Weapon weapon1 = new Weapon(false, true, false, "Mayalaran", "Sword", 2);
        x.inventory.addWeapon(weapon1);
        x.equipWeapon(weapon1);

        while(true)
        {
            y.takeDamage(x.attack());
            System.out.println(y.getName() + " current hit points: " + y.showCurrentHealth());
            if(y.showCurrentHealth() == 0)
            {
                winner = x.getName();
                break;
            }

            x.takeDamage(y.attack());
            System.out.println(x.getName() + " current hit points: " + x.showCurrentHealth());
            if(x.showCurrentHealth() == 0)
            {
                winner = y.getName();
                break;
            }
        }
        System.out.println("\nThe winner is " + winner);
    }
}
