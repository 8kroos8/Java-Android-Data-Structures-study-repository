public class Task {
    public static void main(String[] args) {
        final int CURRENT_YEAR = 2026;
        int birthYear = 2005;
        int age = CURRENT_YEAR - birthYear;

        String name = "Eden";
        System.out.println("My name is " + name + ".");
        System.out.println("I am " + age + " years old.");

        double height = 1.7;
        System.out.println("My height is " + height + " m.");

        boolean hasStartedThesis = false;
        System.out.println("Have I started my thesis yet: " + hasStartedThesis);
    }
}
