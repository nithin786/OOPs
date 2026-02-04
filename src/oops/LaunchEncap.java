package oops;
class Student1
{
	int age;
	void setAge(int age) 
	{
		this.age=age;
	}
	int getAge(){
		return age;
	}
}
public class LaunchEncap 
{

	public static void main(String[] args) 
	{
		Student1 student= new Student1();
//		student.age=18;
//		System.out.println(student.age);
		student.setAge(19);
		System.out.println(student.getAge());
		
		Student1 student2 = new Student1();
		student2.setAge(34);
		System.out.println(student2.getAge());



	}

}
