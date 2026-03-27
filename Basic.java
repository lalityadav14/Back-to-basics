import java.util.Scanner;
class Basic {
	
	public static void main(String[] args) {
		
	  Scanner sc=new Scanner(System.in);
	  
	  //string var
	  System.out.println("Enter your name");
	  String name=sc.nextLine();
	  
	  //int var 
	  System.out.println("Enter your age");
	  int Age= sc.nextInt();
	  
	  //float var
	  System.out.println("Enter your percentage");
	    float per= sc.nextFloat();
	    
	    if (per >=35) {
	    System.out.println("pass");
	    }
	    else { 
	    System.out.println("fail");
	    }
	  //bloolean var
	  System.out.println("Enter pass status true/false");
	  Boolean pass= sc.nextBoolean();
	  
	  sc.close();
	  		  
	}
}
