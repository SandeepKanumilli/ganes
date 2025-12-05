package TrainingforSandy;

//Reverse a string ,Check palindrome ,Find factorial (iterative & recursive) ,Fibonacci series
import java.util.*;

public class BasicProblems {

public static void main(String[] args) {
	Scanner s = new Scanner(System.in);
//	System.out.println("Enter a String !!");
//	String x = s.nextLine();
//	
//	System.out.println(ReverseaString(x));
//	palindrom(x);
	System.out.println("Enter a number !!");
	int x = s.nextInt();
	System.out.println(Factorial(x));
	System.out.println(RecursionFact(x));
	System.out.println(fibnacci(x));
	
  }

public static String ReverseaString(String s) {
	String temp = ""  ;
	System.out.println("Entered!!!");
	for( int l = s.length()-1 ; l >= 0 ; l--)
	{
		temp = temp + s.charAt(l);
		
	}
	//System.out.println(temp);

	return temp;
}

public static void palindrom(String x)
{
	
	String reversed = ReverseaString(x);
	if(x.equals(reversed))
	{
		System.out.println("its a palindrom");
	}
	else {
		System.out.println("its not a palindrom!!!!");
	}
	
}
public static int Factorial(int fact)
{
	int temp = 1;
	if(fact == 0 )
	{
		return 0;
	}
	else
	{
		for(int i = fact; i >= 1 ; i --)
		{
			temp = temp * i;
		}
	}
	return temp ;
}
public static int RecursionFact(int f)
{
	if(f==0)
	{
		return 1;
	}
	else
	{
		return f * RecursionFact(f-1);
	}
}
public static int fibnacci(int n)
{
	//f(0) + f(1) = 1
	if(n <= 1)
	{
		return n;
	}
	else
	{
		return fibnacci(n-1) + fibnacci(n-2);
	}
}
}


