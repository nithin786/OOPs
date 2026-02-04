package oops;
class Books1
{
	private String authorName;
	private String bookName;
	private double cost;
	
	Books1(String authorName, String bookName, double cost)
	{	
		
		System.out.println("Param constructor");
		this.authorName=authorName;
		this.bookName=bookName;
		this.cost=cost;
	}
	Books1(String authorName)
	{
		this();
		System.out.println("1 param constructor");
		this.authorName=authorName;
	}
	Books1() 
	{
		this("mansha", "GK" , 834.5);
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
public class LaunchConstrutor3 
{
	public static void main(String[] args)
	{
		Books1 books = new Books1("nithin");
		System.out.println(books.getAuthorName());
		System.out.println(books.getBookName());
		System.out.println(books.getCost());
	}
}
