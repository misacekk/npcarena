import java.util.*;

public interface Behavior {

    // ✅ ZÁKLAD 1
    void act(NPC self, ArrayList<NPC> all);

    // ✅ ZÁKLAD 2
    String getName();
}