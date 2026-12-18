import java.util.*;
public class thirthiethlecture5 {

    public static void main(String[] args) {
        // TreeMap methods

        TreeMap<Integer,String>map = new TreeMap<>();

        map.put(101,"Richa");
        map.put(102,"Mamta");
        map.put(103,"Adarsh");
        map.put(104,"Vinesha");
        map.put(105,"Sachin");


        //all these comes under Navigable Map
        System.out.println(map.firstKey());
        System.out.println(map.lastKey());
        System.out.println(map.firstEntry());
        System.out.println(map.lastEntry());

        System.out.println(map.headMap(103)); //all the key value pair less than the key defined
        System.out.println(map.tailMap(103)); //all the key value pair more than the key defined

        System.out.println(map.subMap(102, 105)); //from- inclusive and to-exclusive 

        //Sorted Map
        System.out.println(map.lowerKey(104)); //lower keys than 104
        System.out.println(map.lowerEntry(104)); //lower key value than 104

        System.out.println(map.floorKey(104)); 
        System.out.println(map.ceilingKey(101)); 
        System.out.println(map.higherEntry(103));

        System.out.println(map.pollFirstEntry());
        System.out.println(map.pollLastEntry());
        System.out.println(map.descendingMap());

        System.out.println(map.tailMap(101));
        System.out.println(map.headMap(102));
        System.out.println(map.subMap(101, 105));

    }
    
}
