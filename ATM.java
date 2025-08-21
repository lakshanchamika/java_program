import java.util.Scanner;
public class ATM {
 public static void  main(String args[]){
 int pin;
 float balance=1000;
 Scanner  sc =new  Scanner(System.in);
 System.out.println("Enter  your pin number:");
 pin=sc.nextInt();

 if(pin==1234){
   System.out.println("enter how  much do you want to withraw:");
   float withrawal_money=sc.nextFloat();

   if(withrawal_money<=balance){

        System.out.println("you've successfully withrawed RS. "+withrawal_money); 
        balance =balance-withrawal_money   ; }
    else{
      System.out.println("you money isn't sufficient");
    }
    
 }else{
  System.out.println("Invalid  pin");
 }


sc.close();
}}