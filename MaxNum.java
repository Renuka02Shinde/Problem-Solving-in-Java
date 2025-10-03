import java.util.*;
public class MaxNum {
    public static void main(String[] args) {
        int a,b,c;
        Scanner sc=null;
        try{
        sc=new Scanner(System.in);
        a=sc.nextInt();
        b=sc.nextInt();
        c=sc.nextInt();
        if(a>b && a>c)
        {
            System.out.println("A is greator than B and C");
        }
        else if(b>a && b>c)
        {
            System.out.println("B is greator than A and C"); 
        }
        else
        {
             System.out.println("C is greator than A and B");
        }
        }finally{
            if(sc!=null)
            {
                sc.close();
            }
        }

    }
    
}
