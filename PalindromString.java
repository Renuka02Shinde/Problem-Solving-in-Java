public class PalindromString {
    public static void main(String args[])
    {
        String s="madam";
        boolean isPal=true;

        int i=0,j=s.length()-1;

        while(i<j)
        {
            if (s.charAt(i)!=s.charAt(j))
            {
                isPal=false;
                break;
            }
             i++;j--;
        }
        System.out.println(isPal?"palindrome":"not palindrome");
    }
    
}
