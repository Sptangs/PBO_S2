// File: Knight.java
public class Knight extends GameCharacter {
    
    public Knight(String name) {
        super(name);
    }

    @Override
    public void attack() {
        System.out.println(this.name + " swings the Excalibur Sword! ⚔️ (Damage: 50)");
    }
}