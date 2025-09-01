package game;

import java.util.Scanner;

public class Logic {
        public static Scanner sc =new Scanner(System.in);

        public static boolean running = true;

        static Player player;
        
        public static void clearScreen(){
            
            for (int i=0; i<20;i++){
                System.out.println("\n");
            }
            
        }
        public static void minorSpace(){
            
            for (int i=0; i<5;i++){
                System.out.println("\n");
            }
            
        }
        public static void continueNext(){
            System.out.println("Press any key to continue");
            sc.next();


        }

        public static void startScreen(){

            boolean setname= false;
            clearScreen();
            System.out.println("END OF THE LINE");
            minorSpace();
            continueNext();
            
            do{
                clearScreen();
                System.out.println("what's your character's name?");
                String name =sc.next();
                player = new Player(name, 20, 20);
                setname=true;
                Story.introduction();
                loop();

            }while(!setname);

        }
        

        public static void continueStory(){

        }

        public static void menu(){
              System.out.println("Welcome to the game menu.");
              System.out.println("Type (1) to continue \n (2) to print your character stats \n (3) to quit");
              int input = sc.nextInt();

                // as player for input 
                //option 1 -- print stats
                //option 2 -- quit
                //option 3 -- f
                if(input ==3 ){
                    running = false;
                }else if(input ==2){
                    player.getStats();
                }else if(input==1){
                    //continueStory();
                }else{
                    System.out.println("please enter a valid option");
                }
                sc.close();
        }

        

        public static void loop() {

            while (running) {
            System.out.println("Welcome to the game. Type 'menu' to exit.");
            String input = sc.nextLine();

            

            
            
            if (input.equalsIgnoreCase("quit")) {
                running = false;
                
                }
                sc.close();

            if(input.equalsIgnoreCase("menu")){
                menu();
            }
        }

        }

        public static String getName() {
             System.out.println("Enter your character name:");
            String name = sc.nextLine();
            return name;
        }

        public static int getChoice(){
            System.out.println("Enter your choice:");
            int choice = sc.nextInt();

            return choice;
        }


}


