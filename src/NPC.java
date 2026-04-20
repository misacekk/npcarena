public class NPC {

    // ✅ ZÁKLAD 5
    private String name;
    private int hp;
    private Behavior behavior;

    // ✅ ZÁKLAD 5
    public NPC(String name, Behavior behavior) {
        this.name = name;
        this.behavior = behavior;
        this.hp = 50;
    }

    // ✅ ZÁKLAD 6
    public void performAction(java.util.ArrayList<NPC> all) {
        behavior.act(this, all);
    }

    // ⭐ BONUS 4
    public boolean isAlive() {
        return hp > 0;
    }

    // ⭐ BONUS 5
    public void printInfo() {
        System.out.println(name + " | HP: " + hp + " | " + behavior.getName());
    }

    public void takeDamage(int dmg) {
        hp -= dmg;
    }

    public void heal(int amount) {
        hp += amount;
        if (hp > 100) hp = 100;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    // ⭐ BONUS 6
    public void setBehavior(Behavior behavior) {
        this.behavior = behavior;
    }
}