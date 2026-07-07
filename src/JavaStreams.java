import javax.swing.text.html.Option;
import java.util.*;
import java.util.stream.Collectors;

public class JavaStreams {

    public static void main(String[] args) {

        List<String> list = Arrays.asList("apple", "banana", "date", "date", "grapefruit", "banana");

        //longest string length wise
        Optional<String> longestString  = list.stream().max(Comparator.comparingInt(String::length));
        System.out.println(longestString.get());

        //list to map
//        Map<String, Long> map = list.stream().collect(Collectors.toMap(e->e,Collectors.counting()));


    }
}
