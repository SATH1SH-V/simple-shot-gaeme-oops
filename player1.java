package simpleGame;

public class player1 {
	
	private String name;
	private String weapon;
	protected int health;
	private boolean proshe;
	player1(String name, String weapon, int health,boolean proshe) {
		this.setName(name);
		this.setWeapon(weapon);
		this.setHealth(health);
		this.setProshe(proshe);
	}
	
	public void gun1() {
		if(this.health <= 0) System.out.println(getName()+" is dead");
		if(this.proshe) {
			this.health -= 10;
			System.out.println(getName()+ " attack by gun1. sathish wear sheld so, health reduced 10. New health is "+this.health);
		}
		else if(this.health > 0) {
			this.health -= 30;
			System.out.println(getName()+ " attack by gun1. health reduced 30. New health is "+this.health);
		}
		if(this.health <= 0) System.out.println(getName()+" is dead");
	}
	
	public void gun2() {
		if(this.health <= 0) System.out.println(getName()+" is dead");
		if(this.proshe) {
			this.health -= 20;
			System.out.println(getName()+ " attack by gun1. sathish wear sheld so, health reduced 20. New health is "+this.health);
		}
		else if(this.health > 0) {
			this.health -= 50;
			System.out.println(getName()+ " attack by gun1. health reduced 50. New health is "+this.health);
		}
		if(this.health <= 0) System.out.println(getName()+" is dead");
	}
	
	public void heal() {
		if(this.health <= 0) System.out.println("Player alread death can't heal");
		else {
			this.health = 100;
			System.out.println("New Health : "+this.health);
		}
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getWeapon() {
		return weapon;
	}

	public void setWeapon(String weapon) {
		this.weapon = weapon;
	}

	public int getHealth() {
		return health;
	}

	public void setHealth(int health) {
		this.health = health;
	}

	public boolean isProshe() {
		return proshe;
	}

	public void setProshe(boolean proshe) {
		this.proshe = proshe;
	}
	
}
