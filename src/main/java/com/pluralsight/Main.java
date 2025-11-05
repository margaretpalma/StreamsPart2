package com.pluralsight;
import java.util.*;
import java.util.Scanner;
import java.util.random.RandomGenerator;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Person> people = new ArrayList<>();
        people.add(new Person("Ezra", "Cooper", 4));
        people.add(new Person("Leah", "London", 11));
        people.add(new Person("Emma", "D'Arcy", 32));
        people.add(new Person("Kristen", "Stewart", 25));
        people.add(new Person("Mia", "Dot", 22));
        people.add(new Person("Robert", "Pattison", 38));
        people.add(new Person("Leah", "Hendrix", 27));
        people.add(new Person("Ezra", "Black", 30));
        people.add(new Person("Clancy", "Stewart", 40));
        people.add(new Person("Dominic", "Dot", 19));


            //stream/filter search
        while(true){
            String searchForName = ConsoleHelper.promptForString("Enter First Or Last Name Or Quit to Exit Program").toLowerCase();

            if(searchForName.equalsIgnoreCase("quit") || searchForName.equalsIgnoreCase("exit")){
                System.out.println("Exiting Program");
                break;
            }

            //stream - turns list into stream - person one by one
            List<Person> personMatches = people.stream()
                    //keep matching ones
                    .filter(person ->
                            person.getFirstName().equalsIgnoreCase(searchForName) ||
                                    person.getLastName().equalsIgnoreCase(searchForName))

                    //turn stream into list
                    .toList();

            if(personMatches.isEmpty()) {
                System.out.println("No Matches Found For: " + searchForName);
            }else {
                personMatches.forEach(System.out::println);
            }
        }


        //average age/ oldest / youngest in list
        //find average
        //map() + reduce() -
        //:: shortens lambda
        //average age
        int totalAge = people.stream().map(Person::getAge).reduce(0,(sum, nextAge) -> sum + nextAge);

        double averageAge = (double) totalAge / people.size();

        int oldest = people.stream().map(Person::getAge).reduce(Integer::max).orElse(0);

        int youngest = people.stream().map(Person::getAge).reduce(Integer::min).orElse(0);

        System.out.println("---Average | Oldest | Youngest ---");
        System.out.printf("Average Age: %2f | Oldest: %d | Youngest : %d%n", averageAge,oldest,youngest);




    }
}