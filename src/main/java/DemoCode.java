import java.util.Arrays;
public class DemoCode{
    public static void main(String[] args) {
        // Base string for testing inspection and modification
        String base = "  Learn Java!  ";
        String emptyStr = "";
        String blankStr = "   ";

        // 1. Basic Inspection Methods
        System.out.println("--- 1. Basic Inspection ---");
        System.out.println("Length: " + base.length());                    // 15
        System.out.println("IsEmpty (base): " + base.isEmpty());            // false
        System.out.println("IsEmpty (emptyStr): " + emptyStr.isEmpty());    // true
        System.out.println("IsBlank (blankStr): " + blankStr.isBlank());    // true
        System.out.println("CharAt index 4: '" + base.charAt(4) + "'");     // 'e'

        // 2. Comparison & Matching Methods
        System.out.println("\n--- 2. Comparison & Matching ---");
        String phrase = "java";
        System.out.println("Equals (case-sensitive): " + phrase.equals("Java"));       // false
        System.out.println("EqualsIgnoreCase: " + phrase.equalsIgnoreCase("Java"));   // true
        System.out.println("CompareTo ('apple' vs 'banana'): " + "apple".compareTo("banana")); // Negative value
        System.out.println("StartsWith '  Le': " + base.startsWith("  Le"));           // true
        System.out.println("EndsWith '!  ': " + base.endsWith("!  "));               // true
        System.out.println("Contains 'Java': " + base.contains("Java"));               // true

        // 3. Searching & Locating Methods
        System.out.println("\n--- 3. Searching & Locating ---");
        String searchTarget = "Mississippi";
        System.out.println("IndexOf 'i': " + searchTarget.indexOf("i"));               // 1
        System.out.println("LastIndexOf 'i': " + searchTarget.lastIndexOf("i"));       // 10

        // 4. Transformation & Modification Methods
        System.out.println("\n--- 4. Transformation & Modification ---");
        System.out.println("ToLowerCase: '" + base.toLowerCase() + "'");    // "  learn java!  "
        System.out.println("ToUpperCase: '" + base.toUpperCase() + "'");    // "  LEARN JAVA!  "
        System.out.println("Trim: '" + base.trim() + "'");                  // "Learn Java!"
        System.out.println("Strip: '" + base.strip() + "'");                // "Learn Java!"
        System.out.println("Concat: " + "Hello ".concat("World"));          // "Hello World"
        System.out.println("Replace 'a' with 'o': " + base.replace('a', 'o')); // "  Leorn Jovo!  "

        // 5. Splitting & Extraction Methods
        System.out.println("\n--- 5. Splitting & Extraction ---");
        String clean = base.trim(); // "Learn Java!"
        System.out.println("Substring(6): '" + clean.substring(6) + "'");              // "Java!"
        System.out.println("Substring(0, 5): '" + clean.substring(0, 5) + "'");        // "Learn"

        String csv = "Apple,Banana,Orange";
        String[] fruits = csv.split(",");
        System.out.println("Split array: " + Arrays.toString(fruits));     // [Apple, Banana, Orange]
    }
}