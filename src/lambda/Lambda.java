package lambda;
/*
DEFINITION :

-- A LAMBDA Expression is a short way to write a function without name .
=> it is Used To Pass behavior (logic) as data

SYNTAX :

-- (parameters) -> expression
or
-- (parameters) -> {
        multip statements
        }

KEY IDEA :

-- lambda = function as a variable

FUNCTIONAL INTERFACE :

-- A Lambda works only with an interface that has :
=> One abstract method
     Example :
             @FunctionalInterface
             interface MyFunction {
                  void execute() ;
             }

ADVANTAGE :

-- Less Code
--Cleaner and readable
--Used in modern JAVA(Streams , Collections , Spring )
*/

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Lambda {
    public static void main(String[] args) {
        List<String> names = List.of("aymen" , "sami" , "osama") ;

        // Lambda :
        names.forEach(name -> System.out.println(name));

        System.out.println("===================================");

        List<String> namees = List.of("aymen" , "sami" , "osama" , "sara" , "Omar") ;

        namees.stream()
                .filter(name -> name.length() > 4)
                .forEach(name -> System.out.println(name));


        System.out.println("===================================");

        namees.stream()
                .map(name -> name.length())
                .forEach(len -> System.out.println(len));





        System.out.println("===================================");


        namees.stream()
                .filter(name -> name.contains(("a")))
                .map(name -> name.toUpperCase())
                .forEach(name -> System.out.println(name));




    }














}
