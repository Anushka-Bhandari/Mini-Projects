import java.util.*;
import timeline.*;
import checklist.*;

public class HealthOS {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int pin = 1220;
        int choice;

        System.out.print("enter your pin: ");
        int entered_pin = sc.nextInt();

        if(entered_pin != pin){
            System.out.println("invalid pin!");
        }
        else{
            System.out.println("Welcome Anushka");
            do{
                System.out.println("***** HealthOS *****");
                System.out.println("1. Timeline & Summary");
                System.out.println("2. Checklist");
                System.out.println("3. Exit");

                System.out.print("enter your choice: ");
                choice = sc.nextInt();

                switch(choice){
                    case 1:
                        Timeline.menu(sc);
                        break;
                    case 2:
                        Checklist.menu(sc);
                        break;
                    case 3:
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid Choice!");
                        break;
                }
            }while(choice != 3);
        }
        sc.close();
    }
}
