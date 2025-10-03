import java.util.Scanner;
public class PositNegat {
    public static void main(String[] args) {
        int a;
        Scanner sc=null;
        try{
            sc=new Scanner(System.in);
            System.out.println("enter the value for A");
            a=sc.nextInt();
            if(a<0)
            {
                System.out.println("Number is negative");
            }
            else{
                System.out.println("Number is positive");
            }
        }finally{
            if(sc!=null)
            {
                sc.close();
            }
        }
    }
    
}
