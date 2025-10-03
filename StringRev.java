public class StringRev {
    public static void main (String args[])
    {
        String s="Renuka";
        String rev="";

        for(int i=s.length()-1;i>=0;i--)
        {
           rev+=s.charAt(i);
        }

        System.out.println("Rev of string is"+rev);
    }
    
}
