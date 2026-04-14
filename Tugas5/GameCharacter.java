public abstract class GameCharacter {
    protected String name;

    public GameCharacter(String name) {
        this.name = name;
    }

    public abstract void attack();

    public void characterInfo() {
        System.out.println("Character: " + this.name);
    }
}