import java.util.*;

public class Game {

    Scanner sc = new Scanner(System.in);
    ArrayList<NPC> npcs = new ArrayList<>();

    public void start() {

        // ✅ ZÁKLAD 7
        npcs.add(new NPC("Ork", new AggressiveBehavior()));
        npcs.add(new NPC("Elf", new PassiveBehavior()));
        npcs.add(new NPC("Goblin", new RandomBehavior()));

        int choice;

        do {
            System.out.println("\n1 - další kolo");
            System.out.println("2 - vypiš NPC");
            System.out.println("3 - konec");

            choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) {

                // ✅ ZÁKLAD 9
                for (NPC npc : npcs) {
                    npc.performAction(npcs);
                }

                // ⭐ BONUS 6
                npcs.removeIf(n -> !n.isAlive());

                // ⭐ BONUS 5
                System.out.println("\n--- Stav ---");
                for (NPC npc : npcs) {
                    npc.printInfo();
                }

                // ⭐ BONUS 7
                if (npcs.size() == 1) {
                    System.out.println("Vyhrál: " + npcs.get(0).getName());
                    break;
                }
            }

            // ⭐ BONUS 5
            if (choice == 2) {
                for (NPC npc : npcs) {
                    npc.printInfo();
                }
            }

        } while (choice != 3);
    }
}