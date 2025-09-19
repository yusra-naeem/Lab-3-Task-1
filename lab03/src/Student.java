public class Student{
	static int counter=1;
	private String id;
	private String name;
	private String address;
	private String dateOfBirth;
	private String gender;

	Student(){
		id="SP25-BCS-000";
		name="unkknown";
		address="Dream Gardens";
		dateOfBirth= "20 March 2006";
		gender="Female";
	}

		
	Student(String name, String id, String dateOfBirth, String address,  String gender){
		this.id=id;
		this.name=name;
		this.address=address;
		this.dateOfBirth=dateOfBirth;
		this.gender=gender;
	}

	
	Student(String name, String address, String dateOfBirth, String gender){
		this.id="SP25-BCS- "+counter++;
		this.name=name;
		this.address=address;
		this.dateOfBirth=dateOfBirth;
		this.gender=gender;
	}


	public String getName(){
		
		return name;
	}

	public void setName(String name){
		if (name !=null)
		this.name=name;
	}

	public String getAddress(){
		return address;	
	}
	
	public void setAddress(String address){
		if (address !=null)
		this.address=address;
	}

	public String getid(){
		return id;
	}

	public void setID(String id){
		if (id !=null)
		this.id=id;
	}

	public String getdateOfBirth(){
		return dateOfBirth;
	}
	
	public void setDateOfBirth(String dateOfBirth){
		if (dateOfBirth !=null)
		this.dateOfBirth=dateOfBirth;
	}

	public String getgender(){
		return gender;
	}
	
	public void setgender(String Gender){
		if (gender !=null)
		this.gender=gender;
	}
	
	public String toString() {
    		return "ID: " + id + ", Name: " + name + ", DOB: " + dateOfBirth + 
           	", Address: " + address + ", Gender: " + gender;
}

	
}