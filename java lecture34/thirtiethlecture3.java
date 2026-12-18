import java.util.*;

public class thirtiethlecture3 {
    public static void main(String[] args) {
        // RollNo,Names
        Map<Integer,String> map = new HashMap<>();
        map.put(101,"Aditya");
        map.put(102,"Rohit");
        map.put(103,"Rohan");

        map.size();
        map.isEmpty();

        map.containsKey(101);//O(log n)
        //map.containsValue("richa"); //O(n)


        System.out.println(map.get(101)); 
        //System.out.println(map.get(107));
        System.out.println(map.put(104,"richa")); //-->null when add new value  //if we update value then return old value

        map.remove(101);
        Map<Integer,String>map2 = new HashMap<>();
        map2.put(1,"adi");
        map2.put(2,"priya");
        map2.put(3,"rishi");

        map.putAll(map2);

        // map.clear();

        Set<Integer> set = map2.keySet(); //return set of integer (key)
        System.out.println(set);

        Collection <String> c = map.values(); //collection of values 
        System.out.println(c);

        //to get pair of key value -->Entry is an interface
        Set<Map.Entry<Integer,String>> entries = map.entrySet();
        System.out.println(entries);

        System.out.println(map.getOrDefault(102,"Unknown"));

        System.out.println(map.putIfAbsent(104,"Abhay"));

        //put -->always replaces 
        // putIfAbsent() --> does not replace existing value, if does not exist only then put the value and key

        map.remove(101);
        map.remove(101,"aditya"); //if both key value matches then remove

        map.replace(102,"priya"); //replace the value of the key
    //how replace is different from put --> replace , replaces the value existing , but put change the value if not exist, if exist updates it , replace always update

    map.replace(102,"aditya","pri" ); //if old value is "aditya" only then it replaces it with new value

    Set<Map.Entry<Integer,String>>entriess = map.entrySet();

    for(Map.Entry<Integer,String>entry:entriess){
        Integer key = entry.getKey();
        String value = entry.getValue();

        System.out.println(key+","+value);
    }

    Map<Integer,String> map3= Map.of(101,"adi",102,"pri",103,"kevat");
    // map3.put(104,"ashiya"); this will throw error

    }
    
}
