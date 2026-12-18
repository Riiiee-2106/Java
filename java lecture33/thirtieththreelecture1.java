import java.util.*;


public class thirtieththreelecture1 {
    public static void main(String[] args) {
        // declaration of set and map
        Set<String>st = new HashSet<>();
        st.add("richa");
        st.add("mansi");
        st.add("anuradha");
        st.add("anshita");

        System.out.println(st.contains("mansi"));
        System.out.println(st.contains("radha"));


        Map<Integer,String> mp = new HashMap<>();
        mp.put(101,"priya");
        mp.put(102,"naina");
        mp.put(103,"sunaina");

        System.out.println(mp.get(101));
        System.out.println(mp.containsKey(105));
    }
    
}
