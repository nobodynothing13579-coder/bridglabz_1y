import java.util.Scanner;
class pp
{
	public static void main(String args[])
{
	Scanner input = new Scanner(System.in);
	 System.out.println("cost price");
	 double cost_price = input.nextDouble();
	 System.out.println("sell price");
	 double sell_price = input.nextDouble();
     double profit = sell_price -  cost_price;
     System.out.println(+profit);
     double profit_percentage = (profit/cost_price)*100	 ;
     System.out.println(+profit_percentage);
}
}	 