import java.util.Scanner;
public class Armstrong {
    
    public static void main(String args[])
    {   
        Scanner sc=new Scanner(System.in);
        
        System.out.println("enter the number you want to check");
        int n=sc.nextInt();
        int original_num=n;
        int last_digit=0,cube=0,sum=0;
        while(n>0)
        {
            last_digit=n%10;
            cube=last_digit*last_digit*last_digit;
            sum=sum+cube;
            n=n/10;

        }
        if(sum==original_num)
        {
            System.out.println("Number is Armstrong number");
        }
        else{
            System.out.println("number is not Armstrong number");
        }
    }
}
