package project;

import java.util.*;
import java.io.*;
public class Appointment implements Serializable {

	private Customer customer;
	private Service service;
	private Date date;
	private double totalPrice;
	private Date time;
	
	public Appointment (Customer customer,Service service,Date date) {
		this.customer=customer;
		this.service=service;
		this.date=date;
		if(customer.getmemberShipType().equals("silver"))
			this.totalPrice=(service.getprice()*0.2);
		else if (customer.getmemberShipType().equals("gold"))
			this.totalPrice=service.getprice()*0.4;
		else if (customer.getmemberShipType().equals("platinum"))
		    this.totalPrice=service.getprice()*0.6;

		
	}
	
	public Customer getcustomer() {
		return customer;
	}
	
	public Service getservice() {
		return service;
	}
	
	public Date getdate() {
		return date;
	}
	public Date gettime() {
		return time;
	}
	public void settime(String time) {
		Calendar c = Calendar.getInstance();
		Date d=c.getTime();

		this.time=d;
	}
	
	
	
	public void setcustomer(Customer customer) {
		this.customer=customer;
	}
	
	public void setservice(Service service) {
		this.service=service;
	}
	
	public void setdate(Date date) {
		this.date=date;
	}
	
	

	@Override
	public String toString() {
		
		return "Customer: " +customer +"Service: "+service +"Date: "+date +"TotalPrice: "+totalPrice+"\n" ;
	}
	
	
	
	
	
}
