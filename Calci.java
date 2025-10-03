import java.util.Scanner;

class Calculate
{  
    int a,b,add,sub,mul,div;
    void getdata( Scanner sc)
    {
    

    System.out.println("enter first number");
    a=sc.nextInt();
    System.out.println("enter second number");
    b=sc.nextInt();
   
    }
    void Addition()
    {
        add=a+b;
        System.out.println("Addition is"+ add);
    }

    void Substraction()
    {
        sub=a-b;
        System.out.println("Substraction is"+ sub);
    }

    void Multiplication()
    {
        mul=a*b;
        System.out.println("Multiplication is"+ mul);
    }

    void Division()
    {
        div=a/b;
        System.out.println("Division is"+ div);
    }



}
public class Calci {
    public static void main(String[] args) {
     Scanner sc =null;
      sc =new Scanner (System.in);
       int ch,choice;
    Calculate c=new Calculate();
    do{
    c.getdata(sc);
    System.out.println("enter which operation you want to perform\n1.Addition\n2.Substraction\n3.Multiplication\n4.Division");
      ch=sc.nextInt();
      switch(ch)
    {
        case 1:
    c.Addition();
    break;
    case 2:
    c.Substraction();
    break;
    case 3:
    c.Multiplication();
    break;
    case 4:
    c.Division();
    break;
    }
    System.out.println("Do you want to continue(0/1)");
    choice=sc.nextInt();
     } while(choice==1);

    sc.close();
}
}
    

