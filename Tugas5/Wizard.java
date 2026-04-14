// File: Wizard.java
public class Wizard extends GameCharacter {
    
    public Wizard(String name) {
        super(name);
    }

    @Override
    public void attack() {
        System.out.println(this.name + " casts a Fireball! 🔥 (Damage: 80)");
    }
}