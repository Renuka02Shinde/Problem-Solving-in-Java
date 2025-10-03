
import java.util.TreeMap;
import java.util.Map;


public class TreeMap1 {
    
    public static void main(String[] args)
    {
        TreeMap<Integer,String>map=new TreeMap<Integer,String>();
        map.put(10,"renuka");
        map.put(5,"samadhan");
        map.put(2,"namit");
        // System.out.println(map);
        // System.out.println(map.containsKey(7));

        System.out.println( map.size());

        System.out.println(map.higherKey(5));
        System.out.println(map.lowerKey(5));
        System.out.println(map.floorKey(5));
        System.out.println(map.ceilingKey(5));


        System.out.println(map.higherEntry(5).getValue());
        System.out.println(map.lowerEntry(5).getValue());

    

        //iterating over TreeMap
        for(Map.Entry<Integer,String>e:map.entrySet())
        {
             System.out.println(e.getKey()+" "+e.getValue());
        }


    }
}
