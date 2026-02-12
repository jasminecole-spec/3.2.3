import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListMethods
{
    public static void main(String[] args) 
  {
    //games that are related through uh type/genre???
    
//     Use the ArrayList and Scanner classes to meet the following requirements. Read through all steps before beginning your program.


// Create a list with at least three String objects.  (Pick a category, then Strings that fit it)
    // Example:  
    // List<Strings> dunkables = new ArrayList<>();
    // dunkables.add("donuts");
    // dunkables.add("kids in a pool");
    // dunkables.add("RD"); 

ArrayList<String> games = new ArrayList<>();
games.add("Silksong");
games.add("OMORI");
games.add("Guilty Gear");


// Use a while loop to offer user changes to the list; Stop when user chooses to quit.
// During each loop:
    // Display your list contents
    // Prompt the user for a command (see example text below)
    // Use a Scanner object and the nextLine method (and others as necessary) to get the command from the user, plus any necessary follow-up value(s)
    // Use ArrayList add, get, set, remove, and/or size methods to perform the user's requested action: 
        // a: add an element to the end of the list
        // i: insert an element at a position
        // d: remove an element at a position
        // r: replace an element at a position
        // q: quit the program

Scanner sc = new Scanner(System.in);
String quit = "q";
String userInput = " ";
while (!(userInput.equals("q")))
{
    System.out.println();
    System.out.println("Game list: " + games);
    System.out.println("Would you like to add (a), insert (i), remove (d), replace (r), or quit (q)?");
    userInput = sc.nextLine();
    if (userInput.equals("a"))
    {
        System.out.println("What game would you like to add?");
        String addedGame = sc.nextLine();
        games.add(addedGame);
        System.out.println("New array: " + games);
        continue;
    }
    else if (userInput.equals("i"))
    {
        System.out.println("What position would you like to insert at? \nPick a position starting from zero. \n(Example: The first game in the list equals zero, the second one equals one, etc.)");
        int insertNumber = sc.nextInt();
        sc.nextLine();
        System.out.println("What game would you like to insert?");
        String insertion = sc.nextLine();
        games.add(insertNumber, insertion);
    }
    else if (userInput.equals("d"))
    {

    }
    else if (userInput.equals("r"))
    {
        System.out.println("Which game would you like to replace? \nPick one starting from zero. \n(Example: The first game in the list equals zero, the second one equals one, etc.)");
        int gameNumber = sc.nextInt();
        sc.nextLine();
        System.out.println("What would you like to replace it with?");
        String replacement = sc.nextLine();
        games.set(gameNumber, replacement);
        System.out.println("New array: " + games);
        continue;
    }
    else if (userInput.equals("q"))
    {
        System.out.println("Quitting...");
    }
    else 
    {
        System.out.println("Invalid input. Please try again.");
    }
}

/*
while user response not q
    get user response
    & do other stuff

*/

// Enhancements:
    // Make the display of your list user-friendly: Print out all items in the list but number them from 1 to n, where n is the size of your list. (Most users are not computer scientists, so they start lists at 1, not 0).  
        // Adjust your code accordingly, since user input will be one off from list index
    // Repeat user prompts until valid input is obtained
    // Validate input by checking for the size of the list when necessary (certain commands)

// Useful additional Scanner method:  hasNextInt() 
    // Inside a while loop that is prompting user for a valid position value:
        // if (!sc.hasNextInt()) { //checks but *does not read/remove* user input

//     System.out.println("Your input must be a number\n");
//     sc.nextLine(); //Since it doesn't contain an int, read & discard the line
//     continue; //Return to top of while loop and repeat user prompt
// }
// position = sc.nextInt();//Now assured it's an int : Read & assign to variable
// sc.nextLine(); //Clear out trailing newline left behind by nextInt()


// Use the following sample output to guide your development and test your functionality.
// 1 : red
// 2 : white
// 3 : blue

// Would you like to (a)dd, (i)nsert, (d)elete, (r)eplace or (q)uit?
// ( Enter just a single letter: a, i, d, r, or q )
// a
// Please enter a *new* color (real or imaginary): 
// popped pimple white


// 1 : red
// 2 : white
// 3 : blue
// 4 : popped pimple white

// Would you like to (a)dd, (i)nsert, (d)elete, (r)eplace or (q)uit?
// ( Enter just a single letter: a, i, d, r, or q )
// i
// Please enter a *new* color (real or imaginary): 
// celeste
// Please enter the position for your update: 
// (must be a number of an item in the list)
// 1


// 1 : celeste
// 2 : red
// 3 : white
// 4 : blue
// 5 : popped pimple white

// Would you like to (a)dd, (i)nsert, (d)elete, (r)eplace or (q)uit?
// ( Enter just a single letter: a, i, d, r, or q )
// d
// Please enter the position for your update: 
// (must be a number of an item in the list)
// 3


// 1 : celeste
// 2 : red
// 3 : blue
// 4 : popped pimple white

// Would you like to (a)dd, (i)nsert, (d)elete, (r)eplace or (q)uit?
// ( Enter just a single letter: a, i, d, r, or q )
// r
// Please enter a *new* color (real or imaginary): 
// Titan blue
// Please enter the position for your update: 
// (must be a number of an item in the list)
// w
// Please enter the position for your update: 
// (must be a number of an item in the list)
// 23
// Please enter the position for your update: 
// (must be a number of an item in the list)
// 0

// Please enter the position for your update: 
// (must be a number of an item in the list)
// 3


// 1 : celeste
// 2 : red
// 3 : Titan blue
// 4 : popped pimple white

// Would you like to (a)dd, (i)nsert, (d)elete, (r)eplace or (q)uit?
// ( Enter just a single letter: a, i, d, r, or q )
// ai

// Would you like to (a)dd, (i)nsert, (d)elete, (r)eplace or (q)uit?
// ( Enter just a single letter: a, i, d, r, or q )
// ugh stop

// Would you like to (a)dd, (i)nsert, (d)elete, (r)eplace or (q)uit?
// ( Enter just a single letter: a, i, d, r, or q )
// q


  }
}