package timeline;

import java.util.*;
public class Timeline{
    private static Event[] events = new Event[100];
    private static int index;
    
    public static void menu(Scanner sc){
        int choice;
        do{
            System.out.println("--- Timeline ---");
            System.out.println("1. Add event");
            System.out.println("2. View event");
            System.out.println("3. View Timeline");
            System.out.println("4. Back");

            System.out.print("enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    System.out.println("enter details: ");
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Date: ");
                    String date = sc.nextLine();
                    System.out.print("Result: ");
                    String result = sc.nextLine();
                    System.out.print("Notes: ");
                    String notes = sc.nextLine();

                    Event event = new Event(title, date, result, notes);

                    events[index++] = event;

                    System.out.println("event added successfully");
                    break;

                case 2:
                    if(index == 0){
                        System.out.println("no events found");
                        break;
                    }

                    System.out.print("enter event title: ");
                    String searchTitle = sc.nextLine();

                    boolean found = false;

                    for(int i=0; i<index; i++){
                        if(events[i].title.equalsIgnoreCase(searchTitle)){
                            System.out.println("Title: " + events[i].title);
                            System.out.println("Date: " + events[i].date);
                            System.out.println("Result: " + events[i].result);
                            System.out.println("Notes: " + events[i].notes);

                            found = true;
                        }
                    }

                    if(!found){
                        System.out.println("event not found");
                    }
                    break;

                case 3:
                    if(index == 0){
                        System.out.println("no events found");
                        break;
                    }

                    for(int i=0; i<index; i++){
                        System.out.println("\nEvent " + (i+1));
                        System.out.println("Title: " + events[i].title);
                        System.out.println("Date: " + events[i].date);
                        System.out.println("Result: " + events[i].result);
                        System.out.println("Notes: " + events[i].notes);
                    }
                    break;

                case 4:
                    System.out.println("back to home");
                    break;

                default:
                    System.out.println("invalid choice!");
                    break;
            }
        }while(choice != 4);
    }
}
