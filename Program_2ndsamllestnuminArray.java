package WeeklyAssignment;

public class Program_2ndsamllestnuminArray {
	public static void main(String args[])
	{
		int [] arr= {1,100,4,3,1,1,7,2,9,1};
		int smallest=Integer.MAX_VALUE;
		int secsmallest=Integer.MAX_VALUE;;
	
		
		for(int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]< smallest)
			{
				secsmallest=smallest;
				smallest=arr[i];
			}
			else if(arr[i]<secsmallest && arr[i]>smallest)
			{
				secsmallest=arr[i];
			}
		}
		System.out.println("smallest"+smallest);
		System.out.println("secSmallest"+secsmallest);
			}
}
