import java.util.*;
public class ReverseNum {
    public static void main(String[] args) {
        Scanner sc=null;
        try{
        sc=new Scanner(System.in);
        int num,rev=0;
        System.out.println("enter the number to be reverse");
        num=sc.nextInt();
        while(num>0)
        {
          rev=(rev*10)+num%10;
          num=num/10;
        }
        System.out.println("reverse of the number is "+rev);
    }finally{
        if(sc!=null)
        {
            sc.close();
        }
    }
    }
    
}
