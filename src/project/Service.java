package project;
import java.io.*;


public class Service  implements Serializable{

	private String name;
	private String duration;
	private double price;
	
	public Service(String name,String duration, double price) {
		this.name=name;
		this.duration=duration;
		this.price=price;
		
	}
	public Service(String name) {
		this.name=name;
		
	}
	
	public String getname() {
		return name;
	}
	
	public String getduration() {
		return duration;
	}
	
	public double getprice() {
		return price;
	}
	
	public void setname(String name) {
		this.name=name;
	}
	
	public void setduration(String duration) {
		this.duration=duration;
	}
	
	public void setprice(double price) {
		this.price=price;
	}

	@Override
	public String toString() {
		
		return "Name: "+name +"Duration: "+duration +"Price: $"+ price;
	}
	
	
	
	
}
