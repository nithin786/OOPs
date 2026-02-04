package oops;

class Multiply
{
	int add(int n1, int n2)
	{
		return n1*n2;
	}
	
	int add(int n1, int n2,int n3)
	{
		return n1*n2*n3;
	}
	float add(float n1, int n2)
	{
		return n1*n2;
	}
	float add(float n1, float n2)
	{
		return n1*n2;
	}
}

public class LaunchMo2 
{

	public static void main(String[] args) 
	{
	
//		Multiply multiply = new Multiply();
//		System.out.println(multiply.add(3, 3));
		System.out.println("Main method with String[] args");


	}
	public static void main(int[] args) 
	{
	
//		Multiply multiply = new Multiply();
//		System.out.println(multiply.add(3, 3));
		System.out.println("Main method with int[] args");


	}
	public static void main(int n1, int n2) 
	{
	
//		Multiply multiply = new Multiply();
//		System.out.println(multiply.add(3, 3));
		System.out.println("Main method with String[] args");


	}

}
