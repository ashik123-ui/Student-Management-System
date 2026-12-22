
public class Person {

    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method Overloading
    public void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public void displayPerson(boolean showAge) {
        System.out.println("Name: " + name);

        if (showAge) {
            System.out.println("Age: " + age);
        }
    }
}
