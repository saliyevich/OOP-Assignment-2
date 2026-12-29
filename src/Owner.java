public class Owner {
    // Fields

    private String name;
    private String phoneNumber;

    // Constructor

    public Owner(String name, String phoneNumber){
        setName(name);
        setPhoneNumber(phoneNumber);
    }

    // Getter

    public String getName() {return name;}

    public String getPhoneNumber() {return phoneNumber;}

    // Setter


    public void setName(String name) {
        if (name == null || name.isBlank()){
            throw new
                    IllegalArgumentException("Please write correct name");
        }
        this.name = name;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()){
            throw new
                    IllegalArgumentException("Please write correct phone number");
        }
        this.phoneNumber = phoneNumber;
    }

    // ToString

    @Override
    public String toString(){
        return "Name: " + name
                + "\n Phone number: " + phoneNumber;
    }


}
