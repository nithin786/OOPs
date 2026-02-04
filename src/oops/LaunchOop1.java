package oops;



class Student{
	int a;
	
	void info() {
		a=4;
		double avg = 45.5;
		System.out.println(a + " " + avg);

	}
	 int data() {
		a=9;
		double avg= 452.2;
		System.out.println(a);

		return 0;
	}
}


public class LaunchOop1 
{

	public static void main(String[] args) 
	{
		Student stu=new Student();
		stu.data();

	}

}
