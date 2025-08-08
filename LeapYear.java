import java.util.Scanner;
public class LeapYear{
        public static void main(String[]args){
         Scanner leap=new Scanner(System.in);
         System.out.print("Enter a year");
         int year=leap.nextInt();
         if ((year%4==0 && year%100==0)||(year%400==0)){
              System.out.print("This year is a leap year");
         }else{
             System.out.print("This year is not a leap year");
          }

    }
}
