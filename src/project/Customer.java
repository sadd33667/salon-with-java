package project;
import java.io.Serializable;

public class Customer implements Serializable {

	private String name;
	private String phoneNumber;
	private String memberShipType;
	
	public  Customer(String name, String phoneNumber,String memberShipType) {
		
		this.name=name;
		this.phoneNumber=phoneNumber;
		this.memberShipType=memberShipType;
		
	}
	public String getname() {
		return name;
	}
	
	public String getphoneNumber() {
		return phoneNumber;
	}
	
	public String getmemberShipType() {
		return memberShipType;
	}
	
	public void setname(String name) {
		this.name=name;
	}
	
	public void setphoneNumber(String phoneNumber ) {
		this.phoneNumber=phoneNumber;
	}
	
	public void setmemberShipType(String memberShipType) {
		this.memberShipType=memberShipType;
	}
	@Override
	public String toString() {
		
		return  "Name: "+ name + "," +"PhoneNumber: " +phoneNumber +","+"MemberShipType: " + memberShipType+"\n";
	}
	
	
}
