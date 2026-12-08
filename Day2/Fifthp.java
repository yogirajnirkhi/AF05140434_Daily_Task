import java.util.Scanner;

class Fifthp
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int age;
        char gender;

        System.out.print("enter your age: ");
        age = sc.nextInt();

        

        if(age > 60)
        {
            System.out.println("rate of interest = 5%");
        }
        else if(age < 60)
        {
        System.out.print("enter your gender (M/F): ");
        gender = sc.next().charAt(0);    
	if(gender == 'M' || gender == 'm')
            {
                System.out.println("rate of interest = 9%");
            }
            else if(gender == 'F' || gender == 'f')
            {
                System.out.println("rate of interest = 9.5%");
            }
            else
            {
                System.out.println("invalid gender");
            }
        }
    }
}