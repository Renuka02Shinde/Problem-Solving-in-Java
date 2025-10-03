import java.util.Scanner;
public class PrimeNum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the last number");
        int num=sc.nextInt();
        int i,j,count=0;
        for(i=1;i<num;i++)
        {
            for(j=2;j<i;j++)
            {
                if(i%j==0)
                {
                    count++;
                }
                
            }
        }
        if(count==2)
        {
            System.out.println("Number is Prime");
        }
        else{
            System.out.println("number is not prime");
        }
    }
    
}
