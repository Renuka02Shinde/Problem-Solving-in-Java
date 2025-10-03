import java.util.Scanner;
public class Sum1ToN {
    public static void main(String[] args) {
        int n,sum=0;
        Scanner sc=null;
        try{
        sc=new Scanner(System.in);
        System.out.println("enter the last limit");
        n=sc.nextInt();
        for(int i=1;i<=n;i++)
        {
             sum=sum+i;
            
        }
         System.out.println("sum of first N numbers is"+ sum);
    }finally{
        if(sc!=null)
        {
            sc.close();
        }
    }
    }
    
}
