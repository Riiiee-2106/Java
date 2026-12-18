import java.util.*;

public class thirtiethfourthlecture2 {

    public static void main(String[] args) {


        // TreeSet --> constructors and methods
        TreeSet<Integer>set = new TreeSet<>(); //this can be TreeSet,NavigableSet not Set

        Set<Integer> set2 = new TreeSet<>(List.of(2,5,7,9));

        set.add(80);
        set.add(10);
        set.add(23);
        set.add(90);
        set.add(50);

        // sorted set interface -->avg time complexity --> O(logn)
        System.out.println(set.first());
        System.out.println(set.last());

        System.out.println(set.headSet(80)); //strictly less than 80 exclusive 

        System.out.println(set.tailSet(80));
        // strictly greater than 80 or equal to 80 inclusive

        System.out.println(set.subSet(23,80)); //from is inclusive and to is exclusive


        //Navigable set -->methods

        // largest number smaller than 80
        System.out.println(set.lower(80));
        System.out.println(set.floor(80));//smaller or equal to 80

        System.out.println(set.higher(80)); //greater than 80 but smallest
        System.out.println(set.ceiling(80)); //greater than 80 or equal to 80


        set.pollFirst(); //poll out 10
        set.pollLast(); //will give first and last value but also takes it out

        System.out.println(set.first()); //23

        System.out.println(set.descendingSet()); //gives set in descending order

        Iterator<Integer> it = set.descendingIterator(); //can also use this to print descending set

        while(it.hasNext()){
            System.out.println(it.next());
        }


        System.out.println(set.headSet(80,true)); //will also add 80 to our set

        System.out.println(set.tailSet(80,false));

        System.out.println(set.subSet(10, false,80,true));

    }
    
}


// Bst -->leftest most node -->smallest
// Bst -->rightest most node -->largest

