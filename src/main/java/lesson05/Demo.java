package lesson05;

public class Demo {
    public static void main(String[] args) {
        String greeting = "Hello";  // not declared final, but never reassigned

        //greeting = "Hi"; // re-assigned → not effectively final

        Runnable r = () -> System.out.println(greeting);
        r.run();
    }
}