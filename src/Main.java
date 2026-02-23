import java.util.Scanner;

public class Main {
    //HEADER
    public static void main(String[] args) {
        System.out.println("✦⋆⭒˚.⋆✧✦⋆⭒˚.⋆✧✦⋆⭒˚.⋆✧✦⋆⭒˚.⋆✧✦⋆⭒˚.⋆✧");
        System.out.println("           Spring Jinx               ");
        String cat = "          /|__/,|   (`(              \n" +
                "         =|o o  |=   ) )             \n";
        System.out.println(cat);
        System.out.println("✦⋆⭒˚.⋆✧✦⋆⭒˚.⋆✧✦⋆⭒˚.⋆✧✦⋆⭒˚.⋆✧✦⋆⭒˚.⋆✧");

        //SCANNER
        Scanner scanner = new Scanner(System.in);

        //START
        System.out.println("Hello welcome to Spring Jinx!");
        System.out.println("1. Lets play!");
        System.out.println("2. Lets quit.");

        int answer = scanner.nextInt();
        System.out.println("answer from user is: " + answer);

        //START
        if (answer == 1) {
            //ENTER LIVING ROOM
            String livingRoomDescription = "You've woken up from a nice cat nap \n" +
                    "in a large cozy room that is dimly lit by a fireplace. \n" +
                    "On the right you see a giant entryway \n" +
                    "leading to the Dining room. \n";

            System.out.println(livingRoomDescription);
            System.out.println("What would you like to do?");
            System.out.println("1. Go through giant entryway.");
            System.out.println("2. Go back to sleep.");
            answer = scanner.nextInt();
            System.out.println("answer from user is:" + answer);

            //GIANT ENTRYWAY
            if (answer == 1) {
                // THROUGH DOOR IS DINING ROOM
                String diningRoomDescription = "A giant table stands in the center. \n" +
                        "With neatly tucked in chairs.\n" +
                        "To your left is the kitchen.\n" +
                        "To your right is a tiny hallway. \n";
                System.out.print(diningRoomDescription);

                System.out.println("\nWhat would you like to do?");
                System.out.println("1. Go through wide door.");
                System.out.println("2. Go in hallway.");
                answer = scanner.nextInt();
                System.out.println("answer from user is:" + answer);

                if (answer == 1) {
                    //WIDE DOOR
                    String kitchenDescription = "Its warm in here and the oven is on.\n" +
                            "It smells like the owner is making...\n" +
                            "FISH!!!\n" +
                            "There is a little area above the stairs leading from the kitchen\n" +
                            "There is a large entryway to the dining room\n";
                    System.out.print(kitchenDescription);

                    System.out.println("\nWhat would you like to do?");
                    System.out.println("1. Go to tiny area.");
                    System.out.println("2. Eat fish");
                    answer = scanner.nextInt();
                    System.out.println("answer from user is:" + answer);

                    if (answer == 1) {
                        //TINY AREA
                        String tinyAreaDescription = "This area is a little dark. \n" +
                                "To your left is a dark stairwell leading downstairs. \n" +
                                "To your right is a giant door. \n";
                        System.out.print(tinyAreaDescription);

                        System.out.println("What would you like to do?\n");
                        System.out.println("1. Go downstairs.");
                        System.out.println("2. Go outside.");
                        answer = scanner.nextInt();
                        System.out.println("answer from user is:" + answer);

                        if (answer == 1) {
                            //DOWNSTAIRS
                            String downstairsDescription = "You look down the stairs. \n" +
                                    "You start feeling afraid. \n" +
                                    "You leave the scene and quit the game. \n" +
                                    "Goodbye!\n";
                            System.out.print(downstairsDescription);
                            System.exit(-1);
                        } else if (answer == 2) {
                            //OUTSIDE
                            String goOutsideDescription = "You look up at the door. \n" +
                                    "You grow cat thumbs to open door. \n" +
                                    "You've decided to run away. \n";
                            System.out.println(goOutsideDescription);
                            System.exit(-1);
                        }
                    } else if (answer == 2) {
                        //EATFISH
                        String eatFishDescription = "You jump on the countertop. \n" +
                                "You see fresh cooked fish. \n" +
                                "You decide to eat fish! \n" +
                                "You get full and chonky! \n" +
                                "Time for a nap! \n" +
                                "You fall asleep a chonky kitty \n" +
                                "You've won the game! \n";
                        System.out.println(eatFishDescription);
                        System.exit(1);
                    }
                } else if (answer == 2) {
                    //HALLWAY
                    String hallwayDescription = "You go into the tiny hallway. \n" +
                            "To your left is a locked room. \n" +
                            "Forward is an open room. \n" +
                            "To your right is the bathroom. \n";
                    System.out.println(hallwayDescription);

                    System.out.println("What would you like to do?");
                    System.out.println("1. Go forward.");
                    System.out.println("2. Go to bathroom.");
                    answer = scanner.nextInt();
                    System.out.println("answer from user is:" + answer);

                    if (answer == 1) {
                        //ROOM
                        String roomDescription = "You go into the room \n" +
                                "There's a big comfy chair sitting in the middle \n" +
                                "To your right there's also a big giant window \n";
                        System.out.println(roomDescription);

                        System.out.println("What would you like to do?");
                        System.out.println("1. Lay on chair.");
                        System.out.println("2. Look out window.");
                        answer = scanner.nextInt();
                        System.out.println("answer from user is:" + answer);

                        if (answer == 1) {
                            //CHAIR
                            String chairDescription = "You jump up on the chair. \n" +
                                    "You tuck yourself up into a ball. \n" +
                                    "You start to feel tired. \n" +
                                    "You fall asleep a cozy kitty. \n" +
                                    "Goodnight kitty~. \n" +
                                    "You win! \n";
                            System.out.println(chairDescription);
                            System.exit(1);

                        } else if (answer == 2) {
                            //WINDOW
                            String windowDescription = "You jump up on the window ledge. \n" +
                                    "You look at the beautiful view~. \n" +
                                    "You feel the warm sun beam. \n" +
                                    "You start to get sleepy. \n" +
                                    "You fall asleep a sunbaked kitty \n";
                            System.out.println(windowDescription);
                            System.exit(1);
                        }

                    } else if (answer == 2) {
                        //BATHROOM
                        String bathroomDescription = "You enter the bathroom. \n" +
                                "To your left a warm bath has been drawn. \n" +
                                "To your right is a toilet. \n" +
                                "Please choose wisely kitty... \n";
                        System.out.print(bathroomDescription);

                        System.out.println("\nWhat would you like to do?");
                        System.out.println("1. Take a bath.");
                        System.out.println("2. Play in toilet.");
                        answer = scanner.nextInt();
                        System.out.println("answer from user is:" + answer);

                        if (answer == 1) {
                            //BATH
                            String bathDescription = "You look at the warm water. \n" +
                                    "Your curious and dip your paws in first. \n" +
                                    "You jump in and take a nice warm bath. \n" +
                                    "Now you're a clean kitty! \n" +
                                    "You've won the game! \n";
                            System.out.println(bathDescription);
                        } else if (answer == 2) {
                            //TOILET
                            String toiletDescription = "You jump up onto the toilet lid. \n" +
                                    "You missed your step and fall in. \n" +
                                    "You are now a stinky toilet cat! \n" +
                                    "Game over. \n";
                            System.out.println(toiletDescription);
                            System.exit(-1);
                        }
                    }
                }
            } else if (answer == 2) {
                //SLEEP
                String sleepDescription = "You decided to go back to sleep. \n" +
                        "Goodnight kitty! \n" +
                        "Game over. \n";
                System.out.println(sleepDescription);
                System.exit(0);
            }
        } else if (answer == 2) {
            //QUIT
            String quitDescription = "You have decided to quit the game! \n" +
                    "Goodbye kitty! \n";
            System.out.println(quitDescription);
            System.exit(0);

        } else {
            //ERROR
            System.out.println("User error not valid direction. \n");
        }
    }
}