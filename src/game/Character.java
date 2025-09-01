package game;

public abstract class Character {
    //public var for every character
    String name;
    int health;
    int atk;

    //constructor
    public Character(String name, int health, int atk){
        this.name =name;
        this.health=health;
        this.atk=atk;
    }
    // public methods for every character
    public abstract int attack();
    public abstract int defend();
}
