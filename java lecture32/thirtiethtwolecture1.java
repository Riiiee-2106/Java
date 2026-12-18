import java.util.*;

public class thirtiethtwolecture1 {

    // list interface
    public static void main(String[] args) {
        List<Integer> l = new ArrayList<>();
            l.add(1);
            l.add(2);
            l.add(3);
            l.add(4);
            l.add(5);

            System.out.println(l.get(2)); //1
            System.out.println(l);
            System.out.println(l.set(1,2));
            System.out.println(l);
            l.add(1,2);
            System.out.println(l);
            l.addAll(l.size(),List.of(6,7,8,9,10));
            System.out.println(l);
            l.remove(1);
            System.out.println(l);

            l.indexOf(10);

            ListIterator<Integer>Li = l.listIterator();
            while(Li.hasNext()){  //Li.hasPrevious
                System.out.print(Li.next()+" "); //Li.previousIndex()
            }


            List<Integer>l1 =  List.of(5,4,3,2,1); //unmodifiable ,immutable
            System.out.println(l1);

            List<Integer> l3 = List.copyOf(l1); //unmodifiable
            System.out.println(l3);



    }
    
}
