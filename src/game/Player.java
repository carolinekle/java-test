package game;

public class Player extends Character{
    public Player(String name, int health, int atk){
        super(name, health, atk);
    }

    public int attack(){

        return 0;

    }
    public int defend(){

        return 0;
    }

    public void getStats(){
        System.out.println("name: " +this.name+"\n");
        System.out.println("health: " +this.health+"\n");
        System.out.println("attack: " +this.atk+"\n");
    }
    
}
