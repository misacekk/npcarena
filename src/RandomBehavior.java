import java.util.*;

public class RandomBehavior implements Behavior {

    private Random rand = new Random();

    // ✅ ZÁKLAD 3C
    @Override
    public void act(NPC self, ArrayList<NPC> all) {

        int action = rand.nextInt(3);

        if (action == 0) {
            if (all.size() <= 1) return;

            NPC target;
            do {
                target = all.get(rand.nextInt(all.size()));
            } while (target == self);

            int damage = rand.nextInt(6) + 2;
            target.takeDamage(damage);

            System.out.println(self.getName() + " náhodně útočí na " + target.getName());
        }

        else if (action == 1) {
            self.heal(2);
            System.out.println(self.getName() + " se trochu léčí");
        }

        else {
            System.out.println(self.getName() + " nic nedělá");
        }
    }

    // ✅ ZÁKLAD 4
    @Override
    public String getName() {
        return "Random";
    }
}