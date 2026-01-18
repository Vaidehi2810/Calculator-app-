import java.util.*;

class Calculator
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no 1 :- ");
        int a = sc.nextInt();
        System.out.println("Enter no 2:- ");
        int b = sc.nextInt();
        
        System.out.println("1. Addition \n2. substarction \n3. Multiplication \n4. Division \n");
        System.out.println("Enter Your Choice ...!!");
        int ch = sc.nextInt();
        int c;
        switch(ch)
        {
            case 1:
                c=a+b;
                System.out.println("Addition is :"+c);
                 break;
            case 2:c=a-b;
                 System.out.println("Substraction is : "+c);
                 break;
            case 3:
                c=a*b;
                System.out.println("Multiplication  is :"+c);
                break;
            case 4:
                c=a/b;
                System.out.println("Division is : "+c);
                break;
            default : 
            System.out.println("Enter correct choice...!!");
        }
        sc.close();
    }
}