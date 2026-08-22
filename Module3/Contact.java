public class Contact{

//Intialize Integers

private final String name;
private final String phone;

//Create a Constructor that takes both fields

public Contact(String name,String phone){
    this.name = name;
    this.phone = phone;
}

//Get Private Fields with a getter for all Privates

public String getName() {return name;}
public String getPhone() {return phone;}



@Override 

public String toString() { 
        return name + " | " + phone;
    } 
}

