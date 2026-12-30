package java8features.defaultmethod;


// From Java 8 onwards, interfaces allow us to declare
// default and static methods.

// Default methods provide backward compatibility.

// Backward compatibility means that when a new feature
// is introduced in a newer version, existing code can
// continue working without requiring modifications.

// For example:
// If we add a new default method to an existing interface,
// the classes that already implement that interface are
// not forced to override or implement the newly added method.

public interface TestDefault {
    public abstract void demo();
    public abstract void show();

     default void fun(){
        System.out.println("Hello everyone");
    }
}
