class Person {
    private String name;
    private String address;
    private String phoneNumber;
    private String emailAddress;

    public Person(String n, String a, String pn, String ea) {
        name = n;
        address = a;
        phoneNumber = pn;
        emailAddress = ea;
    }

    public String getName() {
        return name;
    }

    public void setName(String n) {
        name = n;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String a) {
        address = a;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String pn) {
        phoneNumber = pn;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String ea) {
        emailAddress = ea;
    }

    public String toString() {
        return getClass().getName() + "[name=" + name + "]";
    }

    public String getDetails() {
        String resultString = "Name: " + name + "\n";
        resultString += "Address: " + address + "\n";
        resultString += "Email: " + emailAddress + "\n";
        resultString += "Phone number: " + phoneNumber + "\n";

        return resultString;
    }
}