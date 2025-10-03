import java.util.*;
public class SumOfEvenProductOfOdd {
    public static void main(String[] args) {
        Scanner sc=null;
        sc=new Scanner(System.in);
        try{
            int n,digit,sum=0,product=1;
            System.out.println("enter the number");
              n=sc.nextInt();
              while(n>0)
              {
              digit=n%10;
              if(digit%2==0)
              {
                sum=sum+digit;
              }
              else{
                product=product*digit;
              }
              n=n/10;
        }
        System.out.println("sum is "+sum);
        System.out.println("product is "+product);

        }finally
        {
               if(sc!=null)
               {
                sc.close();
               }
        }
    }
    
}
