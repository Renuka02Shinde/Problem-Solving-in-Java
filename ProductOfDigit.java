import java.util.*;
public class ProductOfDigit {
    public static void main(String[] args) {
        Scanner sc=null;
        sc=new Scanner(System.in);
        int num,product=1,digit;
        System.out.println("enter the number");
        num=sc.nextInt();
        try{
      while(num>0)
        {
          digit=num%10;
          product=  product*digit;
          num=num/10;

        }
        System.out.println("product of digit is"+product);
    }finally{
        if(sc!=null)
        {
            sc.close();
        }
    }
    }
    
}
