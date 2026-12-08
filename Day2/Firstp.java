import java.util.Scanner;

class Firstp
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int num, square;

        System.out.print("Enter a number: ");
        num = sc.nextInt();

        if (num % 2 == 0)
        {
            square = num * num;
            System.out.println("square of the even number = " + square);
        }
    }
}