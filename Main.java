

public class Main{
    public static void main(String[] args) 
    {  
        Player player1 = new Player("", 1.0, 10.0);
        player1.setName("player1");
        System.out.println(player1.getName());
        System.out.println("vie de player1 =" + player1.getHealth());
        player1.setAttack(10);
        player1.dommage(5);
        System.out.println("vie de player1 =" + player1.getHealth());



        Player player2 = new Player("",0.5, 10.0);
        player2.setName("player2");
        System.out.println("attaque de player1 =" + " " +player1.getAttack());
        player2.dommage(player1.getAttack());
        System.out.println(player2.getName());
        System.out.println("vie de player2 =" + " " + player2.getHealth());
    }
}   