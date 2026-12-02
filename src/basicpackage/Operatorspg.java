package basicpackage;

public class Operatorspg {

	public static void main(String[] args) {
		//Arithmetic operators
		int a=40,b=20;
		System.out.println("value of a+b="+(a+b));
		System.out.println("value of a-b="+(a-b));
		System.out.println("value of a*b="+(a*b));
		System.out.println("value of a/b="+(a/b));
		System.out.println("value of a%b="+(a%b));
		
		//Relational operators ==,<,>,>=,<=,!
		System.out.println("value of a==b :"+(a==b));
		System.out.println("value of a>b :"+(a>b));
		System.out.println("value of a<b :"+(a<b));
		System.out.println("value of a>=b :"+(a>=b));
		System.out.println("value of a<=b :"+(a<=b));
		System.out.println("value of a!=b :"+(a!=b));
		
		
		//Assignment operators
		int c=a;
		System.out.println("value of a+=b :"+(a+=b));
		System.out.println("value of a-=b :"+(a-=b));
		System.out.println("value of a=b :"+(a*=b));
		System.out.println("value of a/=b :"+(a/=b));
		System.out.println("value of a=b :"+(a%=b));
		
		//Logical operators
		//  A  B  A&&B  A||B  !A  !B
		//  1  1    1     1    0   0
		//  1  0    0     1    0   1
		//  0  1    0     1    1   0
		//  0  0    0     0    1   1
		
		String username="abc";
		String password ="abcd1@3";
	    System.out.println((username=="abcd" && password=="abcd1@3"));
	    System.out.println((username=="abc" || password=="abcd1@3"));
	    System.out.println(username=="abc");
	    
	    //unary operators
	    int x=5;
	    System.out.println(x++);
	    System.out.println(x);
	    System.out.println(x--);
	    System.out.println(x);
	    
	    
	    System.out.println(++x);
	    System.out.println(--x);
	   
	    //ternary operator 
	   //  variable name=condition?"exp1": "exp2"
	    int c1=10 ,c2=20;
	    String s=c1>c2?"c1 is greater":"c2 is greater";
	    System.out.println(s);
	    
	    
	    
	    
	    
        
	}

}

