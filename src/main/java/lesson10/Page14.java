package lesson10;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Page14
{
    public static void main(String[] args)
    {
        List<String> list = new ArrayList<>();
        list.sort( (s1,s2) -> { return s1.compareTo(s2); } );
        //list.removeIf( (final s) -> s.equals("remove me") );
        list.removeIf( (final String s) -> s.equals("remove me") );
        list.removeIf( (final var s) -> s.equals("remove me") );
        list.forEach( _ -> IO.println("Hello") );
        Comparator<String> sortText = (s1, s2) -> s1.compareTo(s2);
        Collections.sort(list, sortText);
    }
}
