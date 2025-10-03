import java.util.*;
public class Palindrome {
    public static void main(String[] args) {
        Scanner sc=null;
        sc=new Scanner(System.in);
        int rev=0,num;
        System.out.println("enter the number");
        num=sc.nextInt();
        int originalnum=num;
        try{
            while(num>0)
            {
              rev=rev*10+num%10 ;
              num=num/10; 
            }
            if(rev==originalnum)
            {
                System.out.println("Number is Palindrome");
            }
            else
            {
                System.out.println("Number is not Palindrome");
            }
        }finally{
            if(sc!=null){
                sc.close();
            }
        }
    }
}
