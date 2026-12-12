public class Main {
    public static void main(String[] args) {
        String text = " Java Programming is AWESOME! ";

        System.out.println("String.trim() - Removes the empty space from the beginning and the end of a string."
                + "\ntext: " + text + "\ntext.trim(): " + text.trim() + "\n");
        System.out.println("String.length() - Returns the length of a string." + "\ntext.length(): "
                + text.trim().length() + "\n");
        System.out.println("String.toUpperCase() - Turns every lowercase character into an uppercase character in a string."
                + "\ntext.toUpperCase(): " + text.trim().toUpperCase() + "\n");
        System.out.println("String.toLowerCase() - Turns every uppercase character into a lowercase character in a string."
                + "\ntext.toLowerCase(): " + text.trim().toLowerCase() + "\n");
        System.out.println("String.replace() - Replaces the target char or a string with another char or a string."
                + "\ntext.replace(\"Java\", \"Python\"): " + text.trim().replace("Java", "Python") + "\n");
        System.out.println("String.contains() - Returns true if and only if this string contains the specified sequence of char values."
                + "\ntext.contains(\"Programming\"): " + text.contains("Programming") + "\n");
        System.out.println("String.startsWith() - Tests if this string starts with the specified prefix."
                + "\ntext.starsWith(\"Java\"): " + text.trim().startsWith("Java") + "\n");
        System.out.println("String.endsWith() - Tests if this string ends with the specified suffix."
                + "\ntext.endsWith(\"!\"): " + text.trim().endsWith("!") + "\n");
        System.out.println("String.substrin() - Returns a string that is a substring of this string."
                + "\ntext.substring(4, 15): " + text.trim().substring(5, 16) + "\n");
        System.out.println("String.indexOf() - Returns the index within this string of the first occurrence of the specified substring."
                + "\ntext.indexOf(\"is\"): " + text.trim().indexOf("is") + "\n");
    }
}