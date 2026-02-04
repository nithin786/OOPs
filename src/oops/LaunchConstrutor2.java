package oops;
class Books
{
	private String authorName;
	private String bookName;
	private double cost;
	
	Books(String authorName, String bookName, double cost)
	{
		
		this("hari");
		System.out.println("Param constructor");
		this.authorName=authorName;
		this.bookName=bookName;
		this.cost=cost;
	}
	Books(String authorName)
	{
		this();
		System.out.println("1 param constructor");
		this.authorName=authorName;
	}
	Books() 
	{
		System.out.println("Zero param constructor");

	}
	
	
	
	public String getAuthorName() {
		return authorName;
	}
	public String getBookName() {
		return bookName;
	}
	public double getCost() {
		return cost;
	}
	
	
}


public class LaunchConstrutor2 
{

	public static void main(String[] args)
	{
		Books books = new Books("nithin", "java",899.9);
		System.out.println(books.getAuthorName());
		System.out.println(books.getBookName());
		System.out.println(books.getCost());



	}

}
