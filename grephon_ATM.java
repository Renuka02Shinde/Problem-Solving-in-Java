
import java.util.*;
import java.text.DecimalFormat;




class Account{
    DecimalFormat df1=new DecimalFormat("##,###0.00");
    DecimalFormat df2=new DecimalFormat();
    

	private int CN;
	private int pn;
	double CB=2000;
	double SB=1000;
	void setCustomerNo(int cn) {
		CN= cn;
		
		
	}
	void setPINNo(int pn) {
		this.pn = pn;
		
		
	}
	 int getCustomerNO()
	 {
		 return CN;
	 }
	 int getPINNo()
	 {
		 return pn;
	 }
	 
	 void getCurrentBalance()
	 {
		 System.out.println("Current Balance :"+df1.format(CB));
	 }
	 void setCurrentBalance()
	 {
		 System.out.println("Current Balance :"+df2.format(CB));
	 }
	
}

class  OptionMenu extends Account{
	 Scanner s= new Scanner(System.in);
	 HashMap<Integer, Integer> data = new HashMap<Integer, Integer>();

	
	 
	 void getLogin()
	{
		do {
			try
			{
				data.put(11111,111);
				data.put(11112,222);
				data.put(11113,333);
				data.put(11114,444);
				data.put(11115,111);
				
				 System.out.println("Welcom to the ATM ");
				 System.out.print("Enter the Customer No. : ");
				 setCustomerNo(s.nextInt());
				 System.out.println("Enter the pin No: ");
				 setPINNo(s.nextInt());
				 
				int P = getCustomerNO();
				 int Q = getPINNo();
				 
				 if(data.containsKey(P) && data.get(P)== Q)
				 {
					 
					getAccountType();
				 }
				 else
				 {
					 System.out.println("Login failed!");
				 }
			
			}catch( InputMismatchException e) 
			{
				 System.out.println("\nPlease Enter only Numbers");
				 System.out.println("Characters and Sysmbols are not allowed");
				 s.next();
				 getLogin();
			}
			
			
		}while(true);
		 
	}
	


	 void getAccountType() 
	 {
		 System.out.println("\nSelect the Account Type you want to access");
		 System.out.println("\nTypes 1: Current Account");
		 System.out.println("Type 2: Saving Account");
		 System.out.println("Type 3: Exit");
		 System.out.println("Choice: ");
		 
		 
		 int ch= s.nextInt();
		 
		 switch(ch)
		 {
		 case 1: getCurrent();
			 break;
		 case 2:
			 break;
		 case 3:
			 System.out.println("Thank you for visiting");
			 System.out.println("VISIT AGAIN");
			 break;
		 default:
			 	System.out.println("Invalid Choice");
		 		System.out.println("Enter the valid choice");
		 
		 		getAccountType() ;
		 		break;
		 
		 
		 }
		 
	 }
	void getCurrent()
	{
		System.out.println("\nCurrent Account");
		System.out.println("\nType 1: Balance Enquiry");
		System.out.println("Type 2: Withdraw Money");
		System.out.println("Type 3: Deposite Money");
		System.out.print("Choice : ");
		
		int ch= s.nextInt();
		 
		 switch(ch)
		 {
		 case 1: 
			 break;
		 case 2:
			 getSaving();
			 break;
		 case 3:
			 break;
		 case 4:
			 System.out.println("Thank you for visiting");
			 System.out.println("VISIT AGAIN");
			 break;
			 
		 default:
			 	System.out.println("Invalid Choice");
		 		System.out.println("Enter the valid choice");
		 
		 	 getCurrent() ;
		 
		 break;
		 }
	}
	
	void getSaving()
	{
		System.out.println("\nCurrent Account");
		System.out.println("\nType 1: Balance Enquiry");
		System.out.println("Type 2: Withdraw Money");
		System.out.println("Type 3: Deposite Money");
		System.out.print("Choice : ");
		
		int ch= s.nextInt();
		 
		 switch(ch)
		 {
		 case 1: 
         getCurrentBalance();
			 break;
		 case 2:
			 getSaving();
			 break;
		 case 3:
			 break;
		 case 4:
			 System.out.println("Thank you for visiting");
			 System.out.println("VISIT AGAIN");
			 break;
			 
		 default:
			 	System.out.println("Invalid Choice");
		 		System.out.println("Enter the valid choice");
		 
		 	 getCurrent() ;
		 
		 break;
		 }
}


}

public class grephon_ATM extends OptionMenu{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  OptionMenu Om = new OptionMenu();
		  Om.getLogin();
	}

}