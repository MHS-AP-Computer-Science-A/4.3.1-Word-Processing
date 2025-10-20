import java.util.Scanner;

public class WordProcessing {
    //Postcondition: return the excitement level of s where:
    //                 '!' characters give +2 excitement 
    //                 '?' characters give +1 excitement 
    //                 '.' characters give -1 excitement 
    static int excitementLevel(String s){

        return 0;
    }

    //Postcondition: Prints each word of s on its own line
    //               using an indexOf traversal
    static void printWords(String s){

    }


    //Postcondition: Prints the longest word in s
    static String longestWord(String s){

        return "";
    }


    
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a short story: ");
        String story = input.nextLine();

        //Test Excitement Level
        System.out.println("\nExcitement level: " + excitementLevel(story));

        //Test printWords
        System.out.println("\nWords: ");
        printWords(story);

        //Test longestWord
        System.out.println("\nLongest word: " + longestWord(story));
 


        input.close();
    }
}

