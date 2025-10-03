import java.util.Scanner;
public class OddEven {
    public static void main(String[] args) {
        int a;
        Scanner sc=null;
        try{
            sc=new Scanner(System.in);
            System.out.println("enter the value for A");
            a=sc.nextInt();
            if(a%2==0)
            {
                System.out.println("Number is Even");
            }
            else{
                System.out.println("Number is Odd");
            }
        }finally{
            if(sc!=null)
            {
                sc.close();
            }
        }
    }
    
}
