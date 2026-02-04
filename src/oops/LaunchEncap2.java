package oops;
class Employee1
{
	private int id;
	private String name;
	private double salary;
	public int getId()
	{
		return id;
	}
	public void setId(int id) 
	{
		this.id = id;
	}
	public String getName() 
	{
		return name;
	}
	public void setName(String name) 
	{
		this.name = name;
	}
	public double getSalary() 
	{
		return salary;
	}
	public void setSalary(double salary) 
	{
		this.salary = salary;
	}
	
}

public class LaunchEncap2 
{

	public static void main(String[] args) 
	{
		Employee1 employee = new Employee1();
		employee.setId(6);
		employee.setName("nithin");
		employee.setSalary(6757.8);
		
		System.out.println(employee.getId());
		System.out.println(employee.getName());
		System.out.println(employee.getSalary());



		
	}

}
