public class Customer{

private String name;
private String phonenum;
private String idproof;

public Customer(String name, String phonenum, String idproof) {

    if (!phonenum.matches("[6-9][0-9]{9}")) {
        throw new IllegalArgumentException("Invalid Phone Number");
		
    }
	
	if (!name.matches("[A-Za-z ]+")) {
        throw new IllegalArgumentException("Invalid Name");
		
	}
	


if (!idproof.matches("[0-9]{12}") &&
    !idproof.matches("[A-Z]{5}[0-9]{4}[A-Z]")&&
    !idproof.matches("[A-NP-Z][0-9]{7}")) {

    throw new IllegalArgumentException("Invalid ID proof");
}

    this.name = name;
    this.phonenum = phonenum;
    this.idproof = idproof;
}

public String getName() {
    return name;
}

public String getPhoneNum() {
    return phonenum;
}

public String getIdProof() {
    return idproof;
}

}