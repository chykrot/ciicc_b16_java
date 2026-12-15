import java.time.*;

/** 
 * The HelloWorldApp class implements an application that
 * simply prints "Hello World!" to standard output.
 */
class helloWorldApp {
    public static void main(String[] args) {
        LocalDate d1 = LocalDate.of(2000, 11, 10);
        Period age = Period.between(d1, LocalDate.now());

        System.out.println(age.getYears());
        System.out.println(tester());
    }

    public static String tester() {
        return "tester";
    }
}