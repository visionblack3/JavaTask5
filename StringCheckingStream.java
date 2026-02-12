
import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Stream;


class StringCheckingStream{
    public static void main(String[] args)
    {
        ArrayList<String> arr=new ArrayList<>(Arrays.asList("abc","","bbg","rtyy","rrt","","k"));
        Stream<String> b1=arr.stream()
                             .filter(n->n.length()>0);
                             
        b1.forEach(n->System.out.println(n));

        
    }
}