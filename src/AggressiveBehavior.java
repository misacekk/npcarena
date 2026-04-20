import java.util.*;

public class AggressiveBehavior implements Behavior {

    private Random rand = new Random();

    // ✅ ZÁKLAD 3A
    @Override
    public void act(NPC self, ArrayList<NPC> all) {

        if (all.size() <= 1) return;

        NPC target;

        do {
            target = all.get(rand.nextInt(all.size()));
        } while (target == self);

        int damage = rand.nextInt(8) + 3;

        target.takeDamage(damage);

        System.out.println(self.getName() + " útočí na " + target.getName() + " za " + damage);
    }

    // ✅ ZÁKLAD 4A
    @Override
    public String getName() {
        return "Aggressive";
    }
}