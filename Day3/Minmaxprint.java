import java.util.Scanner;
class Main {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
        int i,min, max;
     
        System.out.print("enter first number: ");
        min = sc.nextInt();
        System.out.print("enter second number: ");
        max = sc.nextInt();
        if(min<max){
            for(i=min;i<=max;i++)
                {
                    System.out.println(i);
                }
        }
        else
        {
            for(i=min;i>=max;i--)
                {
                    System.out.println(i);
                }
        }
        }
}
