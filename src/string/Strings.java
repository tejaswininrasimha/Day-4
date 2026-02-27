
public class Strings {

    public static void main(String[] args) {

        String s1 = "Tejaswini";
        String s2 = "tejaswini";
        String s3 = "Java Programming";
        String emptyString = "";

        // length()
        System.out.println("Length of s1: " + s1.length());

        // charAt()
        System.out.println("Character at index 2 in s1: " + s1.charAt(2));

        // toUpperCase()
        System.out.println("Uppercase of s1: " + s1.toUpperCase());

        // equals()
        System.out.println("s1 equals s2: " + s1.equals(s2));

        // compareTo()
        System.out.println("s1 compareTo s2: " + s1.compareTo(s2));

        // contains()
        System.out.println("s3 contains 'Java': " + s3.contains("Java"));

        // trim()
        String trimmed = s1.trim();
        System.out.println("After trim: '" + trimmed + "'");

        // indexOf()
        System.out.println("Index of 'Pro': " + trimmed.indexOf("Pro"));

        // replace()
        System.out.println("After replace: " + trimmed.replace("Java", "Python"));

        // startsWith()
        System.out.println("Starts with 'Java': " + trimmed.startsWith("Java"));

        // endsWith()
        System.out.println("Ends with 'ing': " + trimmed.endsWith("ing"));

        // concat()
        System.out.println("After concat: " + trimmed.concat(" " + s2));

        // isEmpty()
        System.out.println("Is emptyString empty? " + emptyString.isEmpty());

        // split()
        String sentence = "Java is a powerful language";
        String[] words = sentence.split(" ");

        System.out.println("Words after split:");
        for (String word : words) {
            System.out.println(word);


        }
    }}


