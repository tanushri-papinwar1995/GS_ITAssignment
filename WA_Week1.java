package WeeklyAssignment;

public class WA_Week1 {
 public static void main(String args[])
 {
	 float value=87.6F;
	 System.out.println("float value:"+value);
	 
	 //upcasting
	 float marks=87.6F;
	 double marks2=(double)marks;
	 System.out.println("Double value: "+marks2);
		
		
	 //downcasting
	  float marks3=87.6F;
	  int marks4=(int)marks3;
	  System.out.println("int value: "+marks4);
			
	  char ascii=(char)marks4;
	  System.out.println("Character value is : " + ascii); 
 }
}
