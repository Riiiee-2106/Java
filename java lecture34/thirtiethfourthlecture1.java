import java.util.*;

public class thirtiethfourthlecture1 {

    public static void main(String[] args) {
        // Constructors of hashset/linkedhashset

        Set<Integer>set = new HashSet<>(); //16 size bucket , loadfactor 12  after that we do rehashing


        // initial capacity 
        Set<Integer>set2 = new HashSet<>(100);

        //  capacity,load factor 
        Set<Integer> set3 = new HashSet<>(100,0.8f);

        // using another collection
        Set<Integer>set4 = new LinkedHashSet<>(List.of(1,2,3,4,5,6,7,8,9));


    }
    
}
