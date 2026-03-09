
/**
 * Write a description of class HelloWorld here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;

public class HelloWorld
{
	public static void main (String [] args)
	{
		System.out.println("Hello World");
		
		//User input form the console
		String name;
		
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter your name: ");
		name = input.nextLine();
		
		
		System.out.println("Hello " + name);
	}
}