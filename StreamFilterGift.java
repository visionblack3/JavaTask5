import java.util.*;
import java.util.stream.Stream;

class StreamFilterGift {
    public static void main(String[] args) {
        ArrayList<String> students=new ArrayList<>();

        Scanner sc=new Scanner(System.in);

        String temp=null;

        for(int i=0;i<10;i++)
        {
            System.out.print("Enter the name: ");
            temp=sc.nextLine();
            students.add(temp);
            temp=null;
        }

        
        Stream<String> s1=students.stream()
                                  .filter(n->n.startsWith("A")||n.startsWith("a"));

        s1.forEach(n->System.out.println(n));
    }    
}
