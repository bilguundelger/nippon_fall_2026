import java.util.HashMap;

/**
 * A simple phone book that stores contact names and phone numbers.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PhoneBook
{
    private HashMap<String, String> contacts;
    
    public PhoneBook(){
        contacts = new HashMap<>();
    }
    
    public void saveContact(String name, String phoneNumber){
        if (name == null || phoneNumber == null) {
            return;
        }
        contacts.put(name.trim(), phoneNumber.trim());
    }
    
    public String lookupNumber(String name){
        if(contacts.containsKey(name)){
        return contacts.get(name);
    }return "Contact not found";
}
    
    public int getTotalContacts(){
        return contacts.size();
    }
}