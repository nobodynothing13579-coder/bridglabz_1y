import java.util.Scanner;
class Harry
{
	public static void main(String args[])
	{
	Scanner input=new Scanner(System.in);
	System.out.println("enter the birth");
	int birthYear=input.nextInt();
	System.out.println("enter the current age");
	int currentYear=input.nextInt();
	int age_of_Harry=currentYear-birthYear;
	System.out.println("present age of harry =" +age_of_Harry);
}
}
