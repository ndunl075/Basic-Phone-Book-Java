import java.util.*;

public class PhoneBook {

   public static void main(String[] args) {
      Scanner myScanner = new Scanner(System.in);

      // TreeMap with case-insensitive ordering
      TreeMap<String, String> phoneBook = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

      System.out.println("Welcome to [Basic Phonebook]");

      while (true) {
         System.out.printf("\n--- Phone Book Menu ---\n");
         System.out.printf("%s. %-25s\n", "1", "Add a new contact");
         System.out.printf("%s. %-25s\n", "2", "Look up a contact");
         System.out.printf("%s. %-25s\n", "3", "Delete a contact");
         System.out.printf("%s. %-25s\n", "4", "Display all contacts");
         System.out.printf("%s. %-25s\n", "5", "Quit");
         System.out.print("Enter your choice: ");

         String decision = myScanner.nextLine();

         switch (decision) {
            case "1":
               System.out.print("Name: ");
               String phoneName = myScanner.nextLine();
               System.out.print("Number: ");
               String phoneNumber = myScanner.nextLine();
               phoneBook.put(phoneName, phoneNumber);
               System.out.println("Successfully added to [Phone Book]");
               break;

            case "2":
               System.out.print("Enter name (or part of name) to look up: ");
               String searchName = myScanner.nextLine();

               String displaySearch = "Searching for phone number...";
               System.out.print(displaySearch);

               try {
                  Thread.sleep(1200);
                  String clear = "\r" + " ".repeat(displaySearch.length()) + "\r";
                  System.out.print(clear);

                  // First try exact match
                  String foundNumber = phoneBook.get(searchName);
                  if (foundNumber != null) {
                     System.out.printf("%s's number: %s%n", searchName, foundNumber);
                  } else {
                     // If no exact match, try partial matches
                     boolean foundAny = false;
                     for (Map.Entry<String, String> entry : phoneBook.entrySet()) {
                        if (entry.getKey().toLowerCase().contains(searchName.toLowerCase())) {
                           System.out.printf("%-20s : %s%n", entry.getKey(), entry.getValue());
                           foundAny = true;
                        }
                     }
                     if (!foundAny) {
                        System.out.println("[ERROR] No contacts found matching \"" + searchName + "\"");
                     }
                  }
               } catch (InterruptedException e) {
                  e.printStackTrace();
               }
               break;

            case "3":
               System.out.print("Enter the name of the contact you want to delete: ");
               String deleteContact = myScanner.nextLine();
               if (phoneBook.containsKey(deleteContact)) {
                  phoneBook.remove(deleteContact);
                  System.out.println("Contact [" + deleteContact + "] was removed from the phone book");
               } else {
                  System.out.println("[ERROR] contact not found");
               }
               break;

            case "4":
               if (phoneBook.isEmpty()) {
                  System.out.println("Phone book is empty");
               } else {
                  System.out.println("\n--- All Contacts ---");
                  for (Map.Entry<String, String> entry : phoneBook.entrySet()) {
                     System.out.printf("%-20s : %s%n", entry.getKey(), entry.getValue());
                  }
               }
               break;

            case "5":
               String quitMessage = "Quitting program...";
               System.out.print(quitMessage);

               try {
                  Thread.sleep(1200);
                  String clearQuit = "\r" + " ".repeat(quitMessage.length()) + "\r";
                  System.out.print(clearQuit);
                  System.out.println("Goodbye!");
               } catch (InterruptedException e) {
                  e.printStackTrace();
               }
               myScanner.close();
               return;

            default:
               System.out.println("[ERROR] invalid option");
               break;
         }
      }
   }
}