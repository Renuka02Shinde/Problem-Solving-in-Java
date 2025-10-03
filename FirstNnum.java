import java.util.Scanner;
public class FirstNnum {
    public static void main(String[] args) {

       Scanner sc=null;
       try{
      sc =new Scanner(System.in) ;
       int num;
       System.out.println("enter the last limit");
       num=sc.nextInt();
       for(int i=1;i<=num;i++)
       {
        System.out.println(i);
       }
    }finally{
        if(sc!=null)
        {
            sc.close();
        }
    }
    }
    
}
