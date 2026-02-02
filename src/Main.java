import java.util.*;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
        task6();
        task7();
        task8();
        task9();
    }

    // 1. Merge Unique Elements
    public static void task1() {
        System.out.println("Task 1:");
        ArrayList<String> books1 = new ArrayList<>(Arrays.asList("Book A", "Book B", "Book C"));
        ArrayList<String> books2 = new ArrayList<>(Arrays.asList("Book B", "Book D"));
        Set<String> mergedSet = new LinkedHashSet<>(books1);
        mergedSet.addAll(books2);
        ArrayList<String> merged = new ArrayList<>(mergedSet);
        System.out.println(merged);
        System.out.println();
    }

    // 2. Find Maximum Element
    public static void task2() {
        System.out.println("Task 2:");
        ArrayList<String> movies = new ArrayList<>(Arrays.asList("Titanic", "Avengers", "Interstellar", "Up"));
        String longest = "";
        for (String movie : movies) {
            if (movie.length() > longest.length()) {
                longest = movie;
            }
        }
        System.out.println("Longest movie title: " + longest);
        System.out.println();
    }

    // 3. Count Occurrences
    public static void task3() {
        System.out.println("Task 3:");
        ArrayList<String> foods = new ArrayList<>(Arrays.asList("Pizza", "Burger", "Pizza", "Salad", "Pizza"));
        int count = 0;
        for (String food : foods) {
            if (food.equals("Pizza")) {
                count++;
            }
        }
        System.out.println("Pizza appears: " + count + " times");
        System.out.println();
    }

    // 4. Remove All Matching Elements
    public static void task4() {
        System.out.println("Task 4:");
        ArrayList<String> fruits = new ArrayList<>(Arrays.asList("Apple", "Banana", "Orange", "Banana"));
        fruits.removeIf(fruit -> fruit.equals("Banana"));
        System.out.println(fruits);
        System.out.println();
    }

    // 5. Replace All Elements
    public static void task5() {
        System.out.println("Task 5:");
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue"));
        Collections.fill(colors, "Black");
        System.out.println(colors);
        System.out.println();
    }

    // 6. Check Sublist Presence
    public static void task6() {
        System.out.println("Task 6:");
        ArrayList<String> sports = new ArrayList<>(Arrays.asList("Football", "Tennis", "Basketball"));
        ArrayList<String> sublist = new ArrayList<>(Arrays.asList("Football", "Tennis"));
        boolean contains = sports.containsAll(sublist);
        System.out.println("Contains sublist: " + contains);
        System.out.println();
    }

    // 7. Find Index of Element
    public static void task7() {
        System.out.println("Task 7:");
        ArrayList<String> flowers = new ArrayList<>(Arrays.asList("Rose", "Tulip", "Rose", "Lily"));
        System.out.println("First index of Rose: " + flowers.indexOf("Rose"));
        System.out.println("Last index of Rose: " + flowers.lastIndexOf("Rose"));
        System.out.println();
    }

    // 8. Remove Duplicates
    public static void task8() {
        System.out.println("Task 8:");
        ArrayList<String> animals = new ArrayList<>(Arrays.asList("Cat", "Dog", "Cat", "Lion"));
        Set<String> uniqueAnimals = new LinkedHashSet<>(animals);
        animals = new ArrayList<>(uniqueAnimals);
        System.out.println(animals);
        System.out.println();
    }

    // 9. Convert ArrayList to Array
    public static void task9() {
        System.out.println("Task 9:");
        ArrayList<String> cities = new ArrayList<>(Arrays.asList("Paris", "London", "Tokyo"));
        String[] citiesArray = cities.toArray(new String[0]);
        System.out.println(Arrays.toString(citiesArray));
        System.out.println();
    }
}