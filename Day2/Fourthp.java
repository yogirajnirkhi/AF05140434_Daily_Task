import java.util.Scanner;

class Fourthp
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int subcode1, subcode2, subcode3, subcode4, subcode5;
        int total, per, grade;

        System.out.println("enter marks of 5 subjects:");

        System.out.println("88961");
        subcode1 = sc.nextInt();

        System.out.println("88962");
        subcode2 = sc.nextInt();

        System.out.println("88963");
        subcode3 = sc.nextInt();

        System.out.println("88964");
        subcode4 = sc.nextInt();

        System.out.println("88965");
        subcode5 = sc.nextInt();

        if(subcode1 <= 100 && subcode1 >= 0 &&
           subcode2 <= 100 && subcode2 >= 0 &&
           subcode3 <= 100 && subcode3 >= 0 &&
           subcode4 <= 100 && subcode4 >= 0 &&
           subcode5 <= 100 && subcode5 >= 0)
        {
            total = subcode1 + subcode2 + subcode3 + subcode4 + subcode5;
            per = total * 100 / 500;

            System.out.println("total marks = " + total + "/500");
            System.out.println("percentage = " + per + "%");

            grade = per / 10;

            switch(grade)
            {
                case 10:
                    System.out.println("grade = S");
                    break;

                case 9:
                    System.out.println("grade = A");
                    break;

                case 8:
                    System.out.println("grade = B");
                    break;

                case 7:
                    System.out.println("grade = C");
                    break;

                case 6:
                    System.out.println("grade = D");
                    break;

                case 5:
                    System.out.println("grade = E");
                    break;

                default:
                    System.out.println("grade = F");
            }
        }
        else
        {
            System.out.println("You may have entered more than 100 marks for subject/s");
        }
    }
}
