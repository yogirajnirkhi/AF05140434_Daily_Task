import java.util.Scanner;
class Hotel
{
    public static void main(String args[])
    {
    Scanner sc = new Scanner(System.in);
    int switchvar, item, price = 0, total = 0;
    String bill = "";
do
{    
System.out.println("\n THE HOTEL OF NO RETURN");
System.out.println("0. quit");  
System.out.println("1. breakfast");
System.out.println("2. lunch");
System.out.println("3. dinner");    
    switchvar = sc.nextInt();
if(switchvar == 1)
    System.out.println("1. tea-10  2. poha-30  3. dosa-50");
else if(switchvar == 2)
    System.out.println("1. rice-50  2. dal-60  3. thali-100");
else if(switchvar == 3)
    System.out.println("1. roti-15  2. paneer-120  3. biryani-150");
if(switchvar >= 1 && switchvar <= 3)
{
System.out.println("select item:");
item = sc.nextInt();
switch(switchvar * 10 + item)
{
    case 11: price = 10; bill += "tea - 10\n"; break;
    case 12: price = 30; bill += "poha - 30\n"; break;
    case 13: price = 50; bill += "dosa - 50\n"; break;
    case 21: price = 50; bill += "rice - 50\n"; break;
    case 22: price = 60; bill += "dal - 60\n"; break;
    case 23: price = 100; bill += "thali - 100\n"; break;
    case 31: price = 15; bill += "roti - 15\n"; break;
    case 32: price = 120; bill += "paneer - 120\n"; break;
    case 33: price = 150; bill += "biryani - 150\n"; break;
    default: price = 0;
    }
    if(price > 0)
        total += price;
    else
        System.out.println("wrong item");
    }} 
    while(switchvar != 0);
    System.out.println("\n--- FINAL BILL ---");
    System.out.println(bill);
    System.out.println("total = Rs." + total);
    System.out.println("thank you");
    sc.close();
}}


