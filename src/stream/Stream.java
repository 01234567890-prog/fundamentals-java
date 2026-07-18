package stream;
/*
Without Stream :

for (String name : names) {
    if (name.equals("aymen")) {
        System.out.println(name)
     }
}

With Stream :

names.stream()
     .filter(name -> name.equals("aymen"))
     .findAny()
     .orElse("nothing")


==> Stream Is Pipeline to Process Collections In a Clean Way

*/

import java.util.ArrayList;

public class Stream {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("aymen") ;
        names.add("sami") ;
        names.add("osama") ;
        String result = names.stream()
                .filter(name -> name.equals("sami"))
                .findAny()
                .orElse("nothing") ;
        System.out.println(result);
    }
}

