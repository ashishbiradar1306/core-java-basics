package InnerClasses.anonymousinnerclass;
// Anonymous class

public class Demo4 {
    public static void main(String[] args) {
        Person p2 = new Person() {

            String name = "Ashish";

            @Override
            void introduce() {
                greet();
                System.out.println("Hi, I am " + name);
            }

            void greet() {
                System.out.println("Hello");
            }
        };

        p2.introduce();
    }
}

class Person {

    Person() {

    }

    void introduce() {
        System.out.println("Hi, I am a person");
    }
}

