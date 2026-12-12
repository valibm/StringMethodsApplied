public class Main {
    public static void main(String[] args) {
        String text = " Java Programming is AWESOME! ";

        System.out.println("String.trim(): Removes the empty space from the beginning and the end of a string."
                + "\ntext: " + text + "\ntext.trim(): " + text.trim() + "\n");
        System.out.println("String.length(): Returns the length of a string." + "\ntext.length(): "
                + text.trim().length() + "\n");
        System.out.println("String.toUpperCase(): Turns every lowercase character into an uppercase character in a string."
                + "\ntext.toUpperCase(): " + text.trim().toUpperCase() + "\n");
        System.out.println("String.toLowerCase(): Turns every uppercase character into a lowercase character in a string."
                + "\ntext.toLowerCase(): " + text.trim().toLowerCase() + "\n");
    }
}