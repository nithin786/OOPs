package oops;
class Employee
{
	private int id;
	private String name;
	
	Employee(int id, String name) 
	{
		System.out.println("Param construtor");

		this.id=id;
		this.name=name;
	}
	Employee() 
	{
		System.out.println("Zero param construtor");
		id=32;
		name="mansha";

	} 
	
	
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


public class LaunchConstrutor1 
{

	public static void main(String[] args) 
	{
		Employee employee = new Employee(6,"mansha");
//		employee.setId(4);
//		employee.setName("nithin");
		
		System.out.println(employee.getId());
		System.out.println(employee.getName());
		
		Employee employee2 = new Employee();
		System.out.println(employee2.getId());
		System.out.println(employee2.getName());





	}

}
