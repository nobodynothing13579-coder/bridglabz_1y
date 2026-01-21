import java.util.Scanner;
class sam
{
	public static void main(String args[])
	{
		Scanner input = new Scanner (System.in);
		System.out.println("maths");
		double maths = input.nextDouble();
		System.out.println("physics");
		double physics = input.nextDouble();
		System.out.println("chemistry");
		double chemistry = input.nextDouble();
		double avg = maths+physics+chemistry/3;
		System.out.println("avg"+avg);
	}
}
