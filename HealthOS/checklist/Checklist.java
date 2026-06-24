package checklist;

import java.util.*;
public class Checklist {
    private static int index;
    private static ChecklistItem[] items = new ChecklistItem[100];
    public static void menu(Scanner sc){
        int choice;
        do{
            System.out.println("--- Checklist ---");
            System.out.println("1. Add Item");
            System.out.println("2. Mark Complete");
            System.out.println("3. Show Pending");
            System.out.println("4. Show All");
            System.out.println("5. Back");

            System.out.print("enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            
            switch(choice){
                case 1:
                    addItem(sc);
                    break;
                case 2:
                    markComplete(sc);
                    break;
                case 3:
                    showPending();
                    break;
                case 4:
                    showAll();
                    break;
                case 5:
                    System.out.println("back to home");
                    break;
                default:
                    System.out.println("invalid choice");
                    break;
            }
        }while(choice != 5);
    }

    private static void addItem(Scanner sc){
        System.out.print("enter task: ");
        String task = sc.nextLine();
        ChecklistItem item = new ChecklistItem(task, false);
        items[index++] = item;
        System.out.println("task added successfully");
    }

    private static void markComplete(Scanner sc){
        if(index == 0){
            System.out.println("no task found");
            return;
        }

        System.out.print("enter title of completed task: ");
        String completeTitle = sc.nextLine();

        boolean found = false; 

        for(int i=0; i<index; i++){
            if(items[i].task.equalsIgnoreCase(completeTitle)){
                found = true;
                if(items[i].completed){
                    System.out.println("task already completed");
                }
                else{
                    items[i].completed = true;
                    System.out.println("task successfully mark completed");
                }
                break;
            }
        }
        if(!found){
            System.out.println("task not found");
        }
    }

    private static void showPending(){
        if(index == 0){
            System.out.println("checklist empty");
            return;
        }

        boolean pendingFound = false;

        for(int i=0; i<index; i++){
            if(!items[i].completed){
                System.out.println(items[i].task);
                pendingFound = true;
            }
        }

        if(!pendingFound){
            System.out.println("no pending tasks");
        }
    }

    private static void showAll(){
        if(index == 0){
            System.out.println("checklist empty");
            return;
        }

        for(int i=0; i<index; i++){
            if(items[i].completed){
                System.out.println(items[i].task + " [completed]");
            }
            else{
                System.out.println(items[i].task + " [pending]");
            }
        }
    }
}
