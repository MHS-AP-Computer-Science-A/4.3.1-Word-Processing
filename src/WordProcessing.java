import java.util.Scanner;

public class WordProcessing1 {
    //Postcondition: Returns the number of words in s
    //               The number of words is the number of spaces + 1
    static int wordCount(String s){

        return 0;
    }

    //Postcondition: return the excitement level of s where:
    //                 '!' characters give +2 excitement 
    //                 '?' characters give +1 excitement 
    //                 '.' characters give -1 excitement 
    static int excitementLevel(String s){

        return 0;
    }

    // Postcondition: returns a String representing an abbreviation of s
    // consisting of the first letter of each word in s
    // For example, if s = "my cat is wise" then the
    // method will return "mciw"
    static String abbreviation(String s) {
 
        return "";
    }


    
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a short story: ");
        String story = input.nextLine().toLowerCase();

        //Test Word Count
        System.out.println("\nWord count: " + wordCount(story));


        //Test Excitement Level
        System.out.println("\nExcitement level: " + excitementLevel(story));

  
        //Test abbreviation
        System.out.println("\nAbbreviation: " + abbreviation(story));


        input.close();
    }
}

