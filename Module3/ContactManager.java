
import java.util.*;

public class ContactManager {

    public static void main(String[] args) {

        HashMap<String, Contact> contacts = new HashMap<>();

        // Step 4: add contacts here 
        contacts.put("Ahmed Rahman", new Contact("Ahmed Rahman", "646 509 8765"));
        contacts.put("Fatima Ahmed", new Contact("Fatima Ahmed", "646 509 8764"));
        contacts.put("Noor Salaama", new Contact("Noor Salaama", "646 509 8763"));
        contacts.put("Salman Rashid", new Contact("Salman Rashid", "646 509 8762"));
        contacts.put("Rashmi Rayan", new Contact("Rashmi Rayan", "646 509 8761"));

        // Step 5: look up a contact
        Contact foundnone = contacts.get("Ahmed Faisal");
        if (foundnone == null) {
            System.out.println("Contact : " + foundnone + " "+ "Not Found");
        } else {
            System.out.println("Contact Found : " + foundnone.toString());
        }
        Contact found1 = contacts.get("Ahmed Rahman");
        if (found1 == null) {
            System.out.println("Contact Not Found");
        } else {
            System.out.println("Contact Found : " + found1.toString());
        }
       
        // Step 6: print sorted list
        
        ArrayList<Contact> sorted = new ArrayList<>(contacts.values());
        sorted.sort((a,b)->a.getName().compareTo(b.getName()));
        System.out.println("=== All Contacts ===");
        for(Contact employee:sorted){
            System.out.println(employee); 
        }  
    }
}
