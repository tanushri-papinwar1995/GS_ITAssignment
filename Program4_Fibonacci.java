package WeeklyAssignment;

public class Program4_Fibonacci {
	public static void main(String args[])
	{
		int num1=0; //fix value
		int num2=1; //fix value
		int count=10;
		System.out.print(num1+" "+num2+" ");
		int i=1;
		count=count-2;
		while(i<=count)
		{
			int num3=num1+num2;
			System.out.print(num3+" ");
			num1=num2;
			num2=num3;
			i++;
		}
		
	}
}
