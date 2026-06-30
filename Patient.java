package application;

/*
 * Class: CMSC203
 * Instructor: Dr. Grinberg
 * Description: Defines a Patient object that stores patient information,
 * including name, address, phone number, and emergency contact information.
 * Due: 06/29/2026
 * Platform/compiler: Eclipse IDE / Java 21
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Shujaat Azim
 */


public class Patient {

    private String firstName;
    private String middleName;
    private String lastName;
    private String streetAddress;
    private String city;
    private String state;
    private String zipCode;
    private String phoneNumber;
    private String emergencyName;
    private String emergencyPhone;
    
    // no args
    public Patient() {

        firstName = "";
        middleName = "";
        lastName = "";

        streetAddress = "";
        city = "";
        state = "";
        zipCode = "";

        phoneNumber = "";

        emergencyName = "";
        emergencyPhone = "";
    }
    
    // name
    public Patient(String firstName, String middleName, String lastName) {

        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
    }
    
    // full
    public Patient(String firstName, String middleName, String lastName,
            String streetAddress, String city, String state,
            String zipCode, String phoneNumber,
            String emergencyName, String emergencyPhone) {

		 this.firstName = firstName;
		 this.middleName = middleName;
		 this.lastName = lastName;
		
		 this.streetAddress = streetAddress;
		 this.city = city;
		 this.state = state;
		 this.zipCode = zipCode;
		
		 this.phoneNumber = phoneNumber;
		
		 this.emergencyName = emergencyName;
		 this.emergencyPhone = emergencyPhone;
    }
    
	/**
	 * getters and setters, a long list.
	 * code smell: there's got to be a better, 
	 * less repetitive way.
	 */
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getStreetAddress() {
        return streetAddress;
    }

    public void setStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmergencyName() {
        return emergencyName;
    }

    public void setEmergencyName(String emergencyName) {
        this.emergencyName = emergencyName;
    }

    public String getEmergencyPhone() {
        return emergencyPhone;
    }

    public void setEmergencyPhone(String emergencyPhone) {
        this.emergencyPhone = emergencyPhone;
    }
    
    /** builders
     * could potentially be all in one method?
     */
    
    public String buildFullName() {
        return firstName + " " + middleName + " " + lastName;
    }
    
    public String buildAddress() {
        return streetAddress + " " + city + " " + state + " " + zipCode;
    }
    
    public String buildEmergencyContact() {
        return emergencyName + " " + emergencyPhone;
    }
    
    @Override
    public String toString() {
        return "Name: " + buildFullName()
                + "\nAddress: " + buildAddress()
                + "\nPhone Number: " + phoneNumber
                + "\nEmergency Contact: " + buildEmergencyContact();
    }

}

