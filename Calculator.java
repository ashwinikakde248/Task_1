import java.util.Scanner;

public class Calculator
{
	public static void main(String[] args)
	{
        	Scanner sc = new Scanner(System.in);
        	char choice;

        	System.out.println("Calculator");

        	do 
		{
            		System.out.print("\nEnter first number: ");
           		 double num1 = sc.nextDouble();

           		 System.out.print("Enter second number: ");
           		 double num2 = sc.nextDouble();

            		System.out.println("Choose an operation: +  -  *  /");
            		System.out.print("Enter your choice: ");
            		char operator = sc.next().charAt(0);

            		double result = 0;
            		boolean valid = true;

            		switch (operator) 
			{
                		case '+':
                    	result = num1 + num2;
                    	break;

                		case '-':
                    	result = num1 - num2;
                    	break;

                		case '*':
                    	result = num1 * num2;
                    	break;

                		case '/':
                    	if (num2 != 0) 
				{
                        		result = num1 / num2;
                    	} 
				else 
				{
                        		System.out.println("Division by zero is not allowed");
                        		valid = false;
                    	}
                    	break;

                		default:
                    	System.out.println("Invalid operator Please use +, -, *, or /");
                    	valid = false;
           		 }

            		if (valid)
                	System.out.println("Result: " + result);

            		System.out.print("\nDo you want to perform another operation? (y/n): ");
            		choice = sc.next().toLowerCase().charAt(0);

        	} 
		while (choice == 'y');
        	
    }
}