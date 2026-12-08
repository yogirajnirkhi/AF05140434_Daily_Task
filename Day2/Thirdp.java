import java.util.Scanner;

class Thirdp
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("enter a number: ");
        n = sc.nextInt();

        if(n > 0)
        {
            System.out.println("number is positive");
        }
        else if(n < 0)
        {
            System.out.println("number is negative");
        }
        else
        {
            System.out.println("number is neutral");
        }
    }
}