import java.util.ArrayList;

public class PassiveBehavior implements Behavior {

    // ✅ ZÁKLAD 3B
    @Override
    public void act(NPC self, ArrayList<NPC> all) {

        self.heal(3);

        System.out.println(self.getName() + " se léčí (+3 HP)");
    }

    // ✅ ZÁKLAD 4B
    @Override
    public String getName() {
        return "Passive";
    }
}