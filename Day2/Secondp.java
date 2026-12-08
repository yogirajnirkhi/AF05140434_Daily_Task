import java.util.Scanner;

class Secondp
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n, ans;
        System.out.print("enter a number: ");
        n = sc.nextInt();
        if(n > 0)
        {
            ans = n * n * n;
            System.out.println("cube = " + ans);
        }
        else if(n < 0)
        {
            ans = n * n;
            System.out.println("square = " + ans);
        }
        }
    }
