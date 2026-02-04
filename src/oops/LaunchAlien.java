package oops;

class Alien
{
	private int id;
	private String name;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
}
public class LaunchAlien 
{

	public static void main(String[] args) 
	{
		Alien alien = new Alien();
		alien.setId(32);
		alien.setName("nithin");
		System.out.println(alien.getId());
		System.out.println(alien.getName());
		System.out.println(" ");

		System.out.println("****************************");

		Alien alien2 = new Alien();
		alien2.setId(9);
		alien2.setName("Mansha");
		System.out.println(alien2.getId());
		System.out.println(alien2.getName());



	}

}
