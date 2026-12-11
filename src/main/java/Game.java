import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Game {

    public static void main(String[] args) {

        // Create Scanner for collecting user input.
        Scanner scanner = new Scanner(System.in);

        // Collect roblox username from user.
        System.out.print("Username: ");
        String userName = scanner.nextLine(); 

        // Establish role 
        System.out.print("Role: Type P for Parent or B for Baby"); 
        String input = scanner.nextLine(); 

        String role = "";

        if (input.equals("B")) {
            role = "Baby";
        }
        if (input.equals("P")) {
            role = "Parent";
        }
        System.out.println("Your name is " + userName + "and you are a" + role + "."); 

        
        // TODO Create character 
        // FIXME Prompt the user if they are a parent or not, T for true F for false.

        Player you = new Player(userName, 100, true);

        // TODO Print character sheet.

        // Start roblox game.
        printDramaticText("Welcome to Adopt Me! Cue the music!"); 

        // Explain rules  

        printDramaticText("In this game, you have the ability to hatch eggs, take care of pets, and trade them! Nothing is impossible in Adopt Me!"); 

        // Explain how to get money   

        printDramaticText("To obtain more money, keep playing daily for rewards. You also recieve automatic paychecks a couple times a day. You already start off with 100 dollars."); 

        // Hatch an egg (Roll a dice so that the pet is random)
        System.out.print("Press Enter to hatch a Basic Egg.");
        scanner.nextLine();

        Pet pet1 =  null;

        int roll = (int)(Math.random() * 5) + 1;
        Ascii.drawD20(roll); 
        //Create scenarios for when each animal from the basic egg is hatched using if statements. 
        if(roll == 1) { 
            System.out.print("You hatched a Clockwork Mouse! Gah, your new pal is so cute. What would you like to name this little guy?.");
            pet1 = new Pet ("Clockwork Mouse", 100, 100, "Common");  
            String pet1_name = scanner.nextLine();   

        }
        if(roll == 2) { 
            System.out.print("You hatched a Poodle! Gah, your new pal is so cute. What would you like to name this little guy?.");
            pet1 = new Pet ("Poodle", 100, 100, "Uncommon");  
            String pet1_name = scanner.nextLine();

        } 

        if(roll == 3) { 
            System.out.print("You hatched a limited edition Teddy Bear Friend! Gah, your new pal is so cute. What would you like to name this little guy?.");
            pet1 = new Pet ("Teddy Bear Friend", 100, 100, "Uncommon");  
            String pet1_name = scanner.nextLine();

        } 

         if(roll == 4) { 
            System.out.print("You hatched an Orca! Gah, your new pal is so cute. What would you like to name this little guy?.");
            pet1 = new Pet ("Orca", 100, 100, "Ultra-Rare");  
            String pet1_name = scanner.nextLine(); 

        }

         if(roll == 5) { 
            System.out.print("You hatched a limited edition Teddy Bear Friend! Gah, your new pal is so cute. What would you like to name this little guy?.");
            pet1 = new Pet ("Alicorn", 100, 100, "Legendary");  
            String pet1_name = scanner.nextLine(); 

        }

        // Day 2 
        System.out.print("It is the next day. Collect your daily reward."); 

        you.dinero += 75; 

        // Hungry and Thirsty Pet 
        System.out.print("Your little buddy," + pet1.name + ", is hungry and thirsty. Press E to feed them an apple and quench their thirst with water. This will cost you some money since these products aren't free." );  
        scanner.nextLine();  
        you.dinero -= 25;  

        // Collect check 

        System.out.print("Collect your automatic check.");  
        you.dinero += 50;  
        scanner.nextLine();  

        // TODO print dinero using you.dinero

        // Hatch another egg. 

        System.out.print("Press Enter to hatch a 2019 Christmas Egg.");
        scanner.nextLine();

        Pet pet2 = null;

        roll = (int)(Math.random() * 3) + 1;
        Ascii.drawD20(roll); 
        //Create scenarios for when each animal from the basic egg is hatched using if statements. 
        if(roll == 1) { 
            System.out.print("You hatched a Robin! Gah, your new pal is so cute. What would you like to name this little guy?.");
            pet2 = new Pet ("Robin", 100, 100, "Common");  
            String pet2_name = scanner.nextLine();   

        }
        if(roll == 2) { 
            System.out.print("You hatched a Wolf! Gah, your new pal is so cute. What would you like to name this little guy?.");
            pet2 = new Pet ("Wolf", 100, 100, "Uncommon");  
            String pet2_name = scanner.nextLine();

        } 

        if(roll == 3) { 
            System.out.print("You hatched a limited edition Arctic Fox! Gah, your new pal is so cute. What would you like to name this little guy?.");
            pet2 = new Pet ("Arctic Fox", 100, 100, "Ultra-Rare");  
            String pet2_name = scanner.nextLine();

        }  

        // Day 3
        System.out.print("It is the next day. Collect your daily reward."); 

        you.dinero += 75;  

        //Trade/Roleplay 

        System.out.print("rainbowunicorn22: abc to trade.");  
        System.out.print("It looks like another player wants to trade with you. Press D for Decline or A for Accept. ");  
        String trade_decision = scanner.nextLine();  

        





        // TODO Continue ... 
    }
        
    public static void printDramaticText(String text) {
        // Delay in milliseconds
        int delay = 100; 

        for (char c : text.toCharArray()) {
            System.out.print(c);
            try {
                TimeUnit.MILLISECONDS.sleep(delay);
            } catch (InterruptedException e) {
                System.err.println("Interrupted: " + e.getMessage());
                Thread.currentThread().interrupt();
            }
        }
        System.out.println();
    }
}
