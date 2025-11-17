package program1;

// #1 Write a program that uses the Scanner class and
// the newer IO class to read a user's name and age,
// then print a personalized greeting.

public class Person {
    String name;
    int age;
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String greet() {
        return "Hello, im " + name + ", " + age + " years old!" ;
    }
}
