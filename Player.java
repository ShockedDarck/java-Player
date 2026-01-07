public class Player {
    private String name;
    private double health;
    private double attack;

    

    public Player(String name, double attack, double health) {
        this.name = name;
        this.attack = attack;
        this.health = health;

    }
    public void dommage(double dommage){
        this.health -= dommage;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getHealth() {
        return health;
    }

    public void setHealth(double health) {
        this.health = health;
    }

    public double getAttack() {
        return attack;
    }

    public void setAttack(double attack) {
        this.attack = attack;
    }
}