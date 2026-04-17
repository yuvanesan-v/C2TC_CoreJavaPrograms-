package Day2;

public class StaticDemo {
	static int count;
	static void display()
	{
		count = 20;
		System.out.println("Displaying the static variable count: "+count);
	}
	static {
		System.out.println("this is a static block");
		
	}
	public static void main(String[] args) {
		System.out.println("this is a ");	
		display();
	}
	
	
}
	
	
	
	
	
	


