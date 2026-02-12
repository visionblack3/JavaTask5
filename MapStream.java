import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

class MapStream{
    public static void main(String[] args) {
        List<String> l1= new ArrayList<>(Arrays.asList("aBc","d","eF"));
        Stream<String> s1=l1.stream()
            .map(n->n.toUpperCase());

        s1.forEach(n->System.out.println(n));
        


    }
}