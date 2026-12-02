package oopspackage;

public class ExceptionHandlingpg {
	

	    public static void main(String[] args) {

	        try 
	        {
	        	
	            int a = 10, b = 0;
	            int c = a / b;
	            System.out.println(c);
	        } 
	        catch (Exception e)
	        {
	            System.out.println(e.getMessage());
	        }

	        System.out.println("Hello");

	        try
	        {
	            String s = null;
	            int sLength = s.length();
	            System.out.println(sLength);
	        }
	        catch (NullPointerException e) 
	        {
	            System.out.println(e.getMessage());
	        }

	        System.out.println("HI");

	        try
	        {
	            int ar[] = new int[2];
	            ar[0] = 10;
	            ar[1] = 20;
	            ar[2] = 30;
	        } 
	        catch (ArrayIndexOutOfBoundsException e) 
	        {
	            System.out.println(e.getMessage());
	        }
	    }
	

	
		

}