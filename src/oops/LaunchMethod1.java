package oops;


class Calc
{
	int num1, num2, res;
//	void add() 
//	{
//		num1 =3;
//		num2 =5;
//		res=num1+num2;
//		System.out.println("Result is " +res);
//
//	}
//	void add(int n1, int n2) 
//	{
//		num1 =n1;
//		num2 =n2;
//		res=num1+num2;
//		System.out.println("Result is " +res);
//
//	}
	int add(int n1, int n2)
	{
		num1 = n1;
		num2 = n2;
		res = num1+num2;
		return res;
	}
}
public class LaunchMethod1 
{

	public static void main(String[] args) 
	{
		Calc calc= new Calc();
		//calc.add();
		int result=calc.add(2, 4);
		System.out.println(result);

	}

}
