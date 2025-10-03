import java.util.*;
public class SumOfDigit {
    public static void main(String[] args) {
        Scanner sc=null;
        try{
        sc=new Scanner(System.in);
        int num,sum=0;
        System.out.println("enter the number");
        num=sc.nextInt();
        while(num>0)
        {
          sum=sum+num%10;
          num=num/10;
        }
        System.out.println("sum of the number is "+sum);
    }finally{
        if(sc!=null)
        {
            sc.close();
        }
    }
    }
    
}
