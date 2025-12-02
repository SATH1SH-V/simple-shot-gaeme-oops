package simpleGame;

public class main {
	public static void main(String[] args) {
		
		System.out.println("Hello world..");
		player1 p1 = new player1("Sathish","Ak47",100,true);
		p1.gun1();
		p1.gun2();
		p1.heal();
		
		player1 p2 = new player1("Vijay","Dubleshot",100,false);
		p2.gun2();
		p2.gun2();
	}
}
