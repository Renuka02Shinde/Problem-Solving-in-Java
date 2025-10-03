import java.util.*;
import java.util.ArrayList;
import java.util.Collections;

public class ArrayList1 {
    public static void main(String[]args)
    {
      ArrayList<Integer>lst=new ArrayList<>();
      //adding the element in arraylist
      lst.add(2);
      lst.add(9);
      lst.add(4);

      //getting elements in arraylist
      System.out.println(lst.get(2));
     System.out.println(lst.get(0));

     //add element in between
     lst.add(1,1);
     System.out.println(lst);

     //setelement
     lst.set(0,5);
     System.out.println(lst);

      //delete element
      lst.remove(3);
      System.out.println(lst);

      //size
      System.out.println(lst.size());

      //iteraring over arraylist

      for(int i=0;i<lst.size();i++)
      {
        System.out.println(lst.get(i));
      }

      //sorting
      Collections.sort(lst);
      System.out.println(lst);

    }
    
}
