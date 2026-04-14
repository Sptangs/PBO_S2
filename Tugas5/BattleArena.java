// File: BattleArena.java (Main Class)
public class BattleArena {
    public static void main(String[] args) {
        
        GameCharacter[] squad = new GameCharacter[3];
        
        squad[0] = new Knight("Arthur");
        squad[1] = new Wizard("Merlin");
        squad[2] = new Knight("Lancelot"); 

        System.out.println("=== Polymorphic Attack Simulation ===");
        
        for (GameCharacter character : squad) {
            character.attack(); 
        }
    }
}