package oops;


class Addition
{
	int add (int n1, int n2)
	{
		return n1+n2;
	}
	int add (int n1, int n2, int n3)
	{
		return n1+n2+n3;
	}
	float add (float n1, int n2)
	{
		return n1+n2;
	}
	float add (float n1, float n2)
	{
		return n1+n2;
	}
	double add (double n1, int n2, int n3)
	{
		return n1+n2+n3;
	}
}

public class LaunchMo1 
{

	public static void main(String[] args) 
	{
		Addition addition= new Addition();
		System.out.println(addition.add(4, 5));
		System.out.println(addition.add(3.4, 9,9));
		System.out.println(addition.add(2, 3, 32));


	}

}
