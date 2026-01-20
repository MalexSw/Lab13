
import java.lang.reflect.*;
import lib.Book;

public class ReflectionClass {

    public static void main(String[] args) throws Exception {

        System.out.println("===Creating Class Objects ===");

        Class<?> class1 = Class.forName("lib.Book");

        Book bookObj = new Book(101, "Java Programming", "J. Doe", "Programming", "Tech Press");
        Class<?> class2 = bookObj.getClass();
        Class<?> class3 = Book.class;

        System.out.println(class1.getName());
        System.out.println(class2.getName());
        System.out.println(class3.getName());

        System.out.println("\n===Methods ===");

        for (Method method : class1.getDeclaredMethods()) {

            System.out.println("Method Name: " + method.getName());
            System.out.println("Return Type: " + method.getReturnType());
            System.out.println("Modifier: "
                    + Modifier.toString(method.getModifiers()));
            System.out.println("-------------------");
        }

        System.out.println("\n===Access Private Field ===");

        Class<?> bookSuperClass = class1.getSuperclass();
        Field field = bookSuperClass.getDeclaredField("onLoan");
        field.setAccessible(true);

        System.out.println("Old Value: " + field.get(bookObj));

        field.set(bookObj, true);

        System.out.println("New Value: " + field.get(bookObj));

        System.out.println("\n=== Declared Fields ===");

        for (Field f : class1.getDeclaredFields()) {

            System.out.println("Name: " + f.getName());
            System.out.println("Type: " + f.getType());
            System.out.println("Modifier: "
                    + Modifier.toString(f.getModifiers()));
            System.out.println("-------------------");
        }

        System.out.println("\n=== Superclass Info ===");

        Class<?> superClass = class1.getSuperclass();

        System.out.println("Superclass: " + superClass.getName());

        System.out.println("\nSuperclass Methods:");
        for (Method m : superClass.getDeclaredMethods()) {
            System.out.println(m.getName());
        }

        System.out.println("\nSuperclass Fields:");
        for (Field f : superClass.getDeclaredFields()) {
            System.out.println(f.getName());
        }

        System.out.println("\n=== Constructors ===");

        for (Constructor<?> c : class1.getDeclaredConstructors()) {

            System.out.println("Name: " + c.getName());
            System.out.println("Modifier: "
                    + Modifier.toString(c.getModifiers()));
            System.out.println("Parameters: "
                    + c.getParameterCount());

            System.out.println("-------------------");
        }

        // ---------------------------------------------
        System.out.println("\n=== Private Constructor Usage ===");

        Constructor<?> privateConstructor
                = class1.getDeclaredConstructor(int.class, String.class, String.class, String.class, String.class);

        privateConstructor.setAccessible(true);

        Book newBook
                = (Book) privateConstructor.newInstance(202, "Reflection in Java", "A. Author", "Programming",
                        "Code House");

        System.out.println("Book created!");
        System.out.println("Title: " + newBook.getTitle());
    }
}
