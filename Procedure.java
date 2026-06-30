package application;

/*
 * Class: CMSC203
 * Instructor: Dr. Grinberg
 * Description: Defines a Procedure object that stores information
 * about a medical procedure, including the procedure name, date,
 * practitioner, and charge.
 * Due: 06/29/2026
 * Platform/compiler: Eclipse IDE / Java 21
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Shujaat Azim
 */

public class Procedure {
	private String procedureName;
	private String procedureDate;
	private String practitionerName;
	private double charge;
	
	// no args
	public Procedure() {
	    procedureName = "";
	    procedureDate = "";
	    practitionerName = "";
	    charge = 0.0;
	}
	
	// name + date
	public Procedure(String procedureName, String procedureDate) {
	    this.procedureName = procedureName;
	    this.procedureDate = procedureDate;
	}
	
	// full constructor
	public Procedure(String procedureName,
            String procedureDate,
            String practitionerName,
            double charge) {

		this.procedureName = procedureName;
		this.procedureDate = procedureDate;
		this.practitionerName = practitionerName;
		this.charge = charge;
	}
	
	/**
	 * simple, repetitive getters and setters, 
	 * again a very long list.
	 * code smell: there's got to be a better way
	 */
	
	public String getProcedureName() {
	    return procedureName;
	}

	public void setProcedureName(String procedureName) {
	    this.procedureName = procedureName;
	}

	public String getProcedureDate() {
	    return procedureDate;
	}

	public void setProcedureDate(String procedureDate) {
	    this.procedureDate = procedureDate;
	}

	public String getPractitionerName() {
	    return practitionerName;
	}

	public void setPractitionerName(String practitionerName) {
	    this.practitionerName = practitionerName;
	}

	public double getCharge() {
	    return charge;
	}

	public void setCharge(double charge) {
	    this.charge = charge;
	}
	
	// just a toString builder
	@Override
	public String toString() {
	    return "Procedure: " + procedureName
	            + "\nProcedure Date: " + procedureDate
	            + "\nPractitioner: " + practitionerName
	            + "\nCharge: $" + charge;
	}
}
