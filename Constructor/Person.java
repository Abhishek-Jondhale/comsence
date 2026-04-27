class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    Person(Person original) {
        this.name = original.name; 
        this.age = original.age;
    }
    Person() {
        System.out.println("This is a Default Constructor");
        name="Pankaj";
        age=34;

    }
    void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        Person person1 = new Person("Abhishek", 25);
        Person person2 = new Person(person1);
        Person person3 = new Person();

        person3.displayInfo();
        person1.displayInfo();
        person2.displayInfo();

    }
}
