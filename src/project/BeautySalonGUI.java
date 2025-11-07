package project;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class BeautySalonGUI extends JFrame implements Serializable{
	
	public ArrayList<Customer> customers=new ArrayList();
	public ArrayList<Service> services=new ArrayList();
	public ArrayList<Appointment> appointments=new ArrayList();
	private Map<String,Double> membershipDiscounts=new HashMap();
	private Map<String,ArrayList<Appointment>> appointmentMap= new HashMap();
	private SimpleDateFormat dateFormat = new SimpleDateFormat ("yyyy-MM-dd");
	
    	
	private JButton addc, editc,deletec ;
	private JButton adds, edits,deletes ;
	private JButton adda, edita,deletea ;
	private JTextField customerName,customerPhone;
	private JTextField serivceName, servicePrice;
	private JTextArea appointmentdetails;
	private JComboBox <String>membershipCombBox,serivceduration;
	private JScrollPane appoinmentSCroll;
	private JPanel panel ,appointmentpanel,infopanel,servicepanel;
	private JButton viewc,viewa;
	private JComboBox <Service> sc;
	private JComboBox <Customer> cc;
	private JComboBox <Appointment> ac;
	private JButton addRecordButton, saveFileButton;
	private ObjectOutputStream output; 
	private ArrayList recordList;
	private JTextArea outputArea;
	private Map<JButton, Integer> buttonClickCountMap = new HashMap<>(); // Counter map
	 private File appointmentFile, customerFile , serviceFile;

     

	 boolean sa=false;
	public BeautySalonGUI() {
		appointmentFile = new File("salonData_appointments.txt");
		customerFile= new File ("salonData_customers.txt");
		serviceFile=new File ("salonData_services.txt");
		
		JFrame frame1=new JFrame();
		JFrame frame2=new JFrame();
		JFrame frame3=new JFrame();
		
		JPanel panel1=new JPanel();
		panel1.setSize(1000, 1000);
		JLabel label1=new JLabel();
		JButton button1=new JButton("start");
		ImageIcon image1=new ImageIcon("sara.jpeg");
		label1.setIcon(image1);
		label1.setSize(800,600);
		button1.setBackground(new Color(216, 200, 200));
		button1.setBounds(150, 350, 70, 25);
		
		label1.setHorizontalAlignment(JLabel.CENTER);
		label1.setBackground(Color.black);
		label1.add(button1);
		frame1.add(label1);
		frame1.setTitle(" Beauty Salon Managment Systsem");
		frame1.setSize(401, 500);
		frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame1.setVisible(true);
		
		button1.addActionListener(new ActionListener() {
		@Override 
		 public void actionPerformed(ActionEvent e) {
		JFrame frame = new JFrame("Beauty Salon Manegment System ");
		setSize(1000,800);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		cc=new JComboBox<>();
		sc=new JComboBox<>();
		ac=new JComboBox<>();
		panel =new JPanel(new BorderLayout ());
		appointmentpanel=new JPanel(new GridLayout(8,8,2,2));
		appointmentpanel.setBackground(Color.PINK);
		
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new GridLayout(10, 10, 5, 5)); 

		
		Calendar c = Calendar.getInstance();
		c.set(c.DAY_OF_WEEK, c.TUESDAY);
		
		Date d=c.getTime();
		SimpleDateFormat simpleDate = new SimpleDateFormat("yyyy-MM-dd");

		for (int i = 0; i < 7; i++) {
			JLabel date = new JLabel(simpleDate.format(d), SwingConstants.CENTER);
			date.setOpaque(true);
			date.setBackground(new Color(216, 200, 200));
			buttonPanel.add(date);
			c.add(c.DAY_OF_MONTH, 1);
			d = c.getTime();
		}
		JFrame fram = new JFrame(" TABLE ");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 800);
        frame.setLayout(new BorderLayout());
      //  JPanel buttonPanel = new JPanel(new GridLayout(8, 8, 5, 5));

        String[] times = {"09:00", "10:00", "11:00", "12:00", "13:00", "14:00", "15:00", "16:00"};
       

       

        for (int j = 0; j < 8; j++) {
            for (int i = 1; i < 8; i++) {
            	 Date da = c.getTime();
            //	 c.add(c.DAY_OF_MONTH, 1);
                String time = times[j];
                JButton b = new JButton(time);
                b.setBackground(Color.PINK);
                b.setOpaque(true);
                b.setBorderPainted(false);
                buttonClickCountMap.put(b, 0);
               
                b.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                    	
                    	
                    	 openAddAppointmentDialog(simpleDate.format(da), time);
                    	 int count = buttonClickCountMap.get(b);
 						count++;
 						buttonClickCountMap.put(b, count);

 						if (count == 3) {
 							b.setBackground(Color.RED);
 						}
 						
 						deletea.addActionListener(new ActionListener() {
 							public void actionPerformed(ActionEvent e) {
 								b.setBackground(Color.PINK);
 							}
 						}
                    );
                        
                    }
                });
                buttonPanel.add(b);
            }
        }

        
       
       // ((JButton) buttonPanel.getComponent(15)).setBackground(Color.WHITE);
        ((JButton) buttonPanel.getComponent(20)).setBackground(Color.WHITE);
      
        ((JButton) buttonPanel.getComponent(20)).addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            
                JOptionPane.showMessageDialog(null,"BUSSY DAY ","Error", JOptionPane.ERROR_MESSAGE);
                
              
                
            }
        });

       
        frame.add(buttonPanel, BorderLayout.CENTER);
        
       
       // frame.add(new JScrollPane(outputArea), BorderLayout.SOUTH);
		
		infopanel=new JPanel(new GridLayout(4,2,0,0));
	    infopanel.setBackground(Color.PINK);
		
		addc=new JButton ("Add Customer");
		editc=new JButton ("Edit Customer");
		deletec=new JButton ("Delete Customer");
		
		infopanel.add(addc);
		addc.setBackground(new Color(216, 200, 200));
		infopanel.add(editc);
		editc.setBackground(new Color(216, 200, 200));
		infopanel.add(deletec);
		deletec.setBackground(new Color(216, 200, 200));
		
		viewc=new JButton ("View customer ");
		viewa=new JButton ("View appointment ");
	    adds=new JButton ("Add service");
	    edits=new JButton ("Edit service");
	    deletes=new JButton ("Delete service");
	 
	    infopanel.add(adds);
	    adds.setBackground(new Color(216, 200, 200));
	    infopanel.add(edits);
	    edits.setBackground(new Color(216, 200, 200));
	    infopanel.add(deletes);
	    deletes.setBackground(new Color(216, 200, 200));
	    
	    infopanel.add(viewc);
	    viewc.setBackground(new Color(216, 200, 200));
	    infopanel.add(viewa);
	    viewa.setBackground(new Color(216, 200, 200));
	    
	    appoinmentSCroll=new JScrollPane(appointmentdetails);
	    sc=new JComboBox <Service>();
	    
	    
	    adda=new JButton ("Add appointment");
	    edita=new JButton ("Edit appointment");
	    deletea=new JButton ("Delete appointment");
	    
	    appointmentpanel.add(appoinmentSCroll);
	   
	    buttonPanel.add(edita);
		edita.setBackground(new Color(216, 200, 200));

	    buttonPanel.add(deletea);
		deletea.setBackground(new Color(216, 200, 200));

	   
	    panel.add(infopanel, BorderLayout.WEST);
	    panel.add(buttonPanel, BorderLayout.CENTER);
	    
	    add(panel);
	    
	    


     addc.addActionListener(new ActionListener() {

		@Override
		public void actionPerformed(ActionEvent e) {
			customerName=new JTextField();
			customerPhone=new JTextField();
			membershipCombBox=new JComboBox <>(new String [] {"","silver","gold", "platinum"});
			
			JPanel p=new JPanel(new GridLayout(3,2));
			p.add(new JLabel("Name: "));
			p.add(customerName);

			p.add(new JLabel("Phone: "));
		    p.add(customerPhone);

			p.add(new JLabel("MemberShip: "));
			p.add(membershipCombBox);
			
		int op=	JOptionPane.showConfirmDialog(null,p, "Add Customer", JOptionPane.OK_CANCEL_OPTION);
		
		if (op==JOptionPane.OK_OPTION) {
			addcustomer();
			
		}
			
		}
    	 
     });
     
     
     editc.addActionListener(new ActionListener() {

 		@Override
 		public void actionPerformed(ActionEvent e) {
 			
 			cc =new JComboBox<Customer>(customers.toArray(new Customer[0]));
 			 if (cc.getItemCount() == 0) {
                 JOptionPane.showMessageDialog(null, "No customers available to edit.", "Error", JOptionPane.ERROR_MESSAGE);
                 return;
             }
 			
 			JPanel p=new JPanel(new GridLayout(3,2));
 			JPanel pa=new JPanel(new GridLayout(2,2));
 			
             pa.add(new JLabel("Customers"));
 			pa.add(cc);
 			
 			customerName=new JTextField(10);
 			customerPhone=new JTextField(10);
 			membershipCombBox=new JComboBox <>(new String [] {"","silver","gold", "platinum"});
 			
 			
 			p.add(new JLabel("Name: "));
 			p.add(customerName);

 			p.add(new JLabel("Phone: "));
 		    p.add(customerPhone);

 			p.add(new JLabel("MemberShip: "));
 			p.add(membershipCombBox);
 			

 		     cc.addActionListener(new ActionListener() {

 		 		@Override
 		 		public void actionPerformed(ActionEvent e) {
 		 			Customer c =(Customer) cc.getSelectedItem();
 		 			if(c!=null) {
 		 				customerName.setText(c.getname());
 		 				customerPhone.setText(c.getphoneNumber());
 		 				membershipCombBox.setSelectedItem(c.getmemberShipType());
 		 			}
 		 		}	
 		 		});
 		 		
 			int o=JOptionPane.showConfirmDialog(null,pa,"Select",JOptionPane.OK_CANCEL_OPTION);
 			if(o==JOptionPane.OK_OPTION) {
 			
 			int op=	JOptionPane.showConfirmDialog(null,p, "Edit Customer", JOptionPane.OK_CANCEL_OPTION);
 			
 			if (op==JOptionPane.OK_OPTION) {
 				editcustomer();
 			}
 				
 			}}
 			
 		
     	 
      });
     
     
     
     deletec.addActionListener(new ActionListener() {

  		@Override
  		public void actionPerformed(ActionEvent e) {
  			//customerName=new JTextField(10);
  			cc =new JComboBox<Customer>(customers.toArray(new Customer[0]));
  		  if (cc.getItemCount() == 0) {
              JOptionPane.showMessageDialog(null, "No customers available to delete.", "Error", JOptionPane.ERROR_MESSAGE);
              return;
          }
  			JPanel p=new JPanel(new GridLayout(3,2));
  			//p.add(new JLabel("Name: "));
  			p.add(cc);
  			
  			
  			//JOptionPane.showConfirmDialog(customerComboBox,JOptionPane.OK_CANCEL_OPTION);
  			
  			int op=	JOptionPane.showConfirmDialog(null,p, "Delete Customer", JOptionPane.OK_CANCEL_OPTION);
  			
  			if (op==JOptionPane.OK_OPTION) {
  	        int o=	JOptionPane.showConfirmDialog(null,"ARE YOU SURE TO DELETE THIS CUSTOMER ?",
  	        		"Delete Customer", JOptionPane.OK_CANCEL_OPTION);

  			
  			
  			if (o==JOptionPane.OK_OPTION) {
  				deletecustomer();
  			}
  				
  			}}
  			
  		
      	 
       });
     
     
     adds.addActionListener(new ActionListener() {

  		@Override
  		public void actionPerformed(ActionEvent e) {

  			serivceName = new JTextField();
  			servicePrice=new JTextField();
  			serivceduration =new JComboBox <>(new String [] {"","30 Minutes","1 Hour", "1.5 Hour","2 Hour"}) ;
  			
  			JPanel p=new JPanel(new GridLayout(3,2));

  			 p.add(new JLabel("Name: "));
  		     p.add(serivceName);
  		     
  		     p.add(new JLabel("Duration: "));
		     p.add(serivceduration);
  		    
  		     p.add(new JLabel("Price: "));
  		     p.add(servicePrice);
  		    
  		    

  			
  			int op=	JOptionPane.showConfirmDialog(null,p, "Add Customer", JOptionPane.OK_CANCEL_OPTION);
  			
  			if (op==JOptionPane.OK_OPTION) {
  				addservice();
  			}}
  			
       });
     
     edits.addActionListener(new ActionListener() {

   		@Override
   		public void actionPerformed(ActionEvent e) {
   			sc=new JComboBox<Service>(services.toArray(new Service[0]));
   			if (sc.getItemCount() == 0) {
                JOptionPane.showMessageDialog(null, "No services available to edit.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

   			serivceName = new JTextField();
   			servicePrice=new JTextField();
   			serivceduration =new JComboBox <>(new String [] {"","30 Minutes","1 Hour", "1.5 Hour","2 Hour"}) ;
   			
   			JPanel pa=new JPanel(new GridLayout(3,2));
   			pa.add(sc);

   			JPanel p=new JPanel(new GridLayout(3,2));

   			 p.add(new JLabel("Name: "));
   		     p.add(serivceName);
   		    
   		     p.add(new JLabel("Duration: "));
		     p.add(serivceduration);

   		     p.add(new JLabel("Price: "));
   		     p.add(servicePrice);
   		    

 		     sc.addActionListener(new ActionListener() {

 		 		@Override
 		 		public void actionPerformed(ActionEvent e) {
 		 			Service s=(Service) sc.getSelectedItem();
 		 			if(c!=null) {
 		 				serivceName.setText(s.getname());
 		 				servicePrice.setText(String.valueOf( s.getprice()));
 		 				serivceduration.setSelectedItem(s.getduration());
 		 			}
 		 		}	
 		 		});
    	    int o= JOptionPane.showConfirmDialog(null,pa, " Select", JOptionPane.OK_CANCEL_OPTION);
    	    
    	    if (o==JOptionPane.OK_OPTION) {
   			int op=	JOptionPane.showConfirmDialog(null,p, "Edit Service", JOptionPane.OK_CANCEL_OPTION);
   			
   			
   			if (op==JOptionPane.OK_OPTION) {
   				editservice();
   			}}}
   			
        });
     
     
     deletes.addActionListener(new ActionListener() {

   		@Override
   		public void actionPerformed(ActionEvent e) {

   			serivceName = new JTextField();
   			sc=new JComboBox<Service>(services.toArray(new Service[0]));
   		 if (sc.getItemCount() == 0) {
             JOptionPane.showMessageDialog(null, "No services available to delete.", "Error", JOptionPane.ERROR_MESSAGE);
             return;
         }
   			JPanel pa=new JPanel(new GridLayout(3,2));
   			pa.add(sc);

   		
   			JPanel p=new JPanel(new GridLayout(3,2));

   			// p.add(new JLabel("Name: "));
   		     //p.add(serivceName);

     	    int o= JOptionPane.showConfirmDialog(null,pa, " Select", JOptionPane.OK_CANCEL_OPTION);
     	    
     	    if (o==JOptionPane.OK_OPTION) {
    			
   			int op=	JOptionPane.showConfirmDialog(null, "ARE YOU SURE TO DELETE THIS SERVICE?","Delete Service",
   					JOptionPane.OK_CANCEL_OPTION);
   			
   			if (op==JOptionPane.OK_OPTION) {
   				deleteserive();
   			}}
   		}
        });
     
     viewc.addActionListener(new ActionListener() {

    		@Override
    		public void actionPerformed(ActionEvent e) {

    			JTextArea ct=new JTextArea(10,30);
    			StringBuilder c =new StringBuilder();
    			
    			for (Customer ci : customers) {
    				c.append(ci.toString());
    			
    			}
    		   ct.setText(c.toString());
    		   
    		   JScrollPane s=new JScrollPane(ct);
    		   JPanel p=new JPanel (new BorderLayout());
    		   p.add(s,BorderLayout.CENTER);
    		   
    			JOptionPane.showMessageDialog(null,p, "View Customers", JOptionPane.INFORMATION_MESSAGE);
    				
    			}
    			
         });
     
     viewa.addActionListener(new ActionListener() {

 		@Override
 		public void actionPerformed(ActionEvent e) {

 			JTextArea at=new JTextArea(10,30);
 			StringBuilder a =new StringBuilder();
 			
 			for (Appointment ci : appointments) {
 				a.append(ci.toString());
 			}
 		   at.setText(a.toString());
 		   
 		   JScrollPane s=new JScrollPane(at);
 		   JPanel p=new JPanel (new BorderLayout());
 		   p.add(s,BorderLayout.CENTER);
 		   
 			JOptionPane.showMessageDialog(null,p, "View Appiontments", JOptionPane.INFORMATION_MESSAGE);
 				
 			}
 			
      });
     
     edita.addActionListener(new ActionListener() {

  		@Override
  		public void actionPerformed(ActionEvent e) {
  			 if (ac.getItemCount() == 0) {
                 JOptionPane.showMessageDialog(null, "No appointments available to edit.", "Error", JOptionPane.ERROR_MESSAGE);
                 return;
             }
  			
  			editappointment();
  			
  			
  		}});
     
     
     
     deletea.addActionListener(new ActionListener() {

   		@Override
   		public void actionPerformed(ActionEvent e) {
   		 if (ac.getItemCount() == 0) {
             JOptionPane.showMessageDialog(null, "No appointments available to delete.", "Error", JOptionPane.ERROR_MESSAGE);
             return;
         }
   			deleteappointment();
   			
   		
   			
   		}});
      
    // JFrame frame2=new JFrame();
     
    buttonPanel.setBackground(	new Color(220, 220, 216));

     frame.add(panel);
     frame.setVisible(true);

     
		  }
        });
		
		openFiles();
		 loadData();
		
	}
	
	 private void openAddAppointmentDialog( String date, String time) {
	       cc=new JComboBox<>(customers.toArray(new Customer[0]));
	        sc = new JComboBox<>(services.toArray(new Service[0]));

	        JPanel p = new JPanel(new GridLayout(4, 2));
	        p.add(new JLabel("Customer : "));
	        p.add(cc);

	        p.add(new JLabel("Service: "));
	        p.add(sc);

	        p.add(new JLabel("Date: "));
	        p.add(new JLabel(date));

	        p.add(new JLabel("Time: "));
	        p.add(new JLabel(time));

	        int op = JOptionPane.showConfirmDialog(null, p, "Add Appointment", JOptionPane.OK_CANCEL_OPTION);

	        if (op == JOptionPane.OK_OPTION) {
	            addappointment(date, time);
	            
	          
	            
	        }
	    }
	
 	private void addcustomer() {
		String name= customerName.getText();
		String phone = customerPhone.getText();
		String membership = (String) membershipCombBox.getSelectedItem();
		if (!name.isEmpty()&&!phone.isEmpty()) {
			Customer customer =new Customer(name,phone,membership);
			customers.add(customer);
			JOptionPane.showMessageDialog( null,"Customer added : "+name +" , "+ phone +" , "+membership);
			cc.addItem(customer);
			saveToFile();
			saveCustomersToFile();
			 saveData();
			
		}
		else {
			JOptionPane.showMessageDialog( null,"Please enter both phone and name .");
			
			
		}
	}
 	private void openFiles() {
        // Open files for reading existing data
        try {
            if (!appointmentFile.exists()) {
                appointmentFile.createNewFile();
            }
            if (!customerFile.exists()) {
                customerFile.createNewFile();
            }
            if(!serviceFile.exists()) {
            	serviceFile.createNewFile();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private String formatDate(Date date) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return dateFormat.format(date);
    }

   
	
 	 private void saveAppointmentsToFile() {
	        if (!appointments.isEmpty()) {
	            try (BufferedWriter writer = new BufferedWriter(new FileWriter(appointmentFile))) {
	                for (Appointment appointment : appointments) {
	                    writer.write(appointment.getcustomer().getname() + "," +
	                            appointment.getservice().getname() + "," +
	                            formatDate(appointment.getdate()) + "\n");
	                }
	            } catch (IOException e) {
	                e.printStackTrace();
	            }
	        }
	    }

	    private void saveCustomersToFile() {
	        if (!customers.isEmpty()) {
	            try (BufferedWriter writer = new BufferedWriter(new FileWriter(customerFile))) {
	                for (Customer customer : customers) {
	                    writer.write(customer.getname() + "," +
	                            customer.getphoneNumber() + "," +
	                            customer.getmemberShipType() + "\n");
	                }
	            } catch (IOException e) {
	                e.printStackTrace();
	            }
	        }
	    }
	    
	    private void saveSercicesToFile() {
	        if (!services.isEmpty()) {
	            try (BufferedWriter writer = new BufferedWriter(new FileWriter(serviceFile))) {
	                for (Service service : services) {
	                    writer.write(service.getname() + "," +
	                    		service.getduration() + "," +
	                    		service.getprice() + "\n");
	                }
	            } catch (IOException e) {
	                e.printStackTrace();
	            }
	        }
	    }

	    private void saveData() {
	        // Save to file immediately
	        saveAppointmentsToFile();
	        saveCustomersToFile();
	        saveSercicesToFile();

	        // Display saved data in the output area
	      //  displayAppointments();
	    }
 	 private void saveToFile() {
         try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("appointments.dat"))) {
             oos.writeObject(appointments);
         } catch (IOException ex) {
             ex.printStackTrace();
         }
     }
	private void editcustomer () {
		String name= customerName.getText();
		String phone = customerPhone.getText();
		String membership = (String) membershipCombBox.getSelectedItem();
		Customer customer= (Customer) cc.getSelectedItem();
		
	
			if (customer!=null) {
				customer.setname(name);
				customer.setphoneNumber(phone);
				customer.setmemberShipType(membership);
				saveCustomersToFile();
				 saveData();
				JOptionPane.showMessageDialog( null,"Customer Updated : "+name +" , "+phone +" , "+membership);
               return;
               
		}
		JOptionPane.showMessageDialog( null,"Customer not found : "+name );

	}
	
	private void deletecustomer() {
		
		String name= customerName.getText();
		Customer removee =null;
		for (Customer customer : customers ) {
			if(customer.getname().equals(name)) {
				removee=customer;
				 saveData();
				 saveCustomersToFile();
				
				break;
				
			}
		}
		if(removee !=null) {
			
        customers.remove(removee);
        
		JOptionPane.showMessageDialog( null , " Customer deleted  : "+name);

	}
		else {
			JOptionPane.showMessageDialog(null , " Customer not found  : "+name );
		}
		
}
	private void addservice () {
		String name = serivceName.getText();
		String duration =(String) serivceduration.getSelectedItem();
		double price;
		try {
		price = Double.parseDouble(servicePrice.getText());
		}
		catch(NumberFormatException e) {
			JOptionPane.showMessageDialog(null, " Please enter a valid price ");
			return;
			
		}
		
		if(!name.isEmpty()) {
			Service service =new Service(name,duration,price);
			services.add(service);
			sc.addItem(service);
			 saveData();
		        saveSercicesToFile();
			
			
		}
		else {
			JOptionPane.showMessageDialog(null, " Please enter all information ");

		}
	}
	
	private void editservice () {
		String name = serivceName.getText();
		String duration = (String)serivceduration.getSelectedItem();
		double price;
		try {
		price = Double.parseDouble(servicePrice.getText());
		}
		catch(NumberFormatException e) {
			JOptionPane.showMessageDialog(null, " Please enter a valid price ");
			return;
		}
		
		Service service=(Service) sc.getSelectedItem();
	
			if (service!=null) {
				service.setduration(duration);;
				service.setprice(price);
				 saveData();
			        saveSercicesToFile();

				JOptionPane.showMessageDialog( null,"Service Updated : "+name +" , "+duration +" , "+price);
                 return;
                 
			}
			
	
		JOptionPane.showMessageDialog( null,"Service not found : "+name );
		
	}
	
	private void deleteserive() {
		
		
		Service removeser = null;
		Service service=(Service) sc.getSelectedItem();
		
		serivceName.setText(service.getname());
		String name = serivceName.getText();
		
			if ( service.getname().equals(name)) {
				removeser=service;
				 saveData();
			        saveSercicesToFile();

				
			}
	
		
		if(removeser !=null) {
			services.remove(removeser);
			sc.removeItem(name);
			 saveData();
			
			JOptionPane.showMessageDialog( null,"Service deleted : "+name );
			
		}
		else {
			JOptionPane.showMessageDialog( null,"Service not found : "+name );
		}
	}
	
	private void addappointment (final String d,String t)   {
		
		String date = d+" "+t;
		Date date1;
		try {
		 date1=	dateFormat.parse(date);
		} catch (ParseException e) {
			//JOptionPane.showMessageDialog( null," please enter a valid date yyyy-MM-dd " );
			
            return;
		}
		
		Service s=(Service)	 sc.getSelectedItem();
		Customer c=(Customer) cc.getSelectedItem()	; 
		//double total=s.getprice();
		if(s!=null&&c!=null) {
			 
			 Appointment appointment =new Appointment (c,s,date1);
		     appointments.add(appointment);
		     
		     if (!appointmentMap.containsKey(date)) {
		    	 appointmentMap.put(date,new ArrayList<>());
		     }
		     appointmentMap.get(date).add(appointment);
		     ac.addItem(appointment);
		    
		     JOptionPane.showMessageDialog(null, appointment);
		     saveToFile();
		     saveData();
		     saveCustomersToFile();
		     saveAppointmentsToFile();
		        saveSercicesToFile();

		  //   displayAppointments();
		     sa=true;
		    
		}
	}
	
	private void editappointment() {
		ac = new JComboBox<>(appointments.toArray(new Appointment[0]));
		JPanel Panel2 = new JPanel(new GridLayout(2, 2));
		Panel2.add(new JLabel("Appointment: "));
		Panel2.add(ac);
		
		int o = JOptionPane.showConfirmDialog(null, Panel2, "Select Appointment", JOptionPane.OK_CANCEL_OPTION);
		if (o == JOptionPane.OK_OPTION) {
			Appointment appointment = (Appointment) ac.getSelectedItem();
			if (appointment != null) {
				
				cc = new JComboBox<>(customers.toArray(new Customer[0]));
				sc = new JComboBox<>(services.toArray(new Service[0]));
				
				JPanel P = new JPanel(new GridLayout(3, 2));
				P.add(new JLabel("Customer: "));
				P.add(cc);
				P.add(new JLabel("Service: "));
				P.add(sc);
				
				int on = JOptionPane.showConfirmDialog(null, P, "Edit Appointment", JOptionPane.OK_CANCEL_OPTION);
				if (on == JOptionPane.OK_OPTION) {
					Customer Customer = (Customer) cc.getSelectedItem();
					Service Service = (Service) sc.getSelectedItem();
					if (Customer != null && Service != null) {
						appointment.setcustomer(Customer);
						appointment.setservice(Service);
						JOptionPane.showMessageDialog(null, "Appointment updated successfully.");
						 saveData();
					        saveSercicesToFile();
						     saveAppointmentsToFile();


						
					} else {
						JOptionPane.showMessageDialog(null, "Please select both customer and service.");
					}
				}
			} else {
				JOptionPane.showMessageDialog(null, "No appointment selected.");
			}
		}
	}
	
	private void deleteappointment() {
		

		ac = new JComboBox<>(appointments.toArray(new Appointment[0]));
        JPanel p2 = new JPanel(new GridLayout(2, 2));
        p2.add(new JLabel("Appointment: "));
        p2.add(ac);

        int o = JOptionPane.showConfirmDialog(null, p2, "Select Appointment", JOptionPane.OK_CANCEL_OPTION);
        if (o == JOptionPane.OK_OPTION) {
            Appointment appointment = (Appointment) ac.getSelectedItem();
            if (appointment != null) {
                appointments.remove(appointment);
                JOptionPane.showMessageDialog(null, "Appointment deleted successfully.");
                saveData();
   		     saveAppointmentsToFile();

                
            } else {
                JOptionPane.showMessageDialog(null, "No appointment selected.");
            }
        }
	     }
	
	private void viewcustomer() {
		StringBuilder cl=new StringBuilder();
		for (Customer customer:customers) {
			cl.append("Name: ").append(customer.getname()).append(", Phone: ").append(customer.getphoneNumber())
			.append(", Membership: ").append(customer.getmemberShipType()).append("\n");
		}
		JOptionPane.showMessageDialog(null, cl.toString(),"View Customer",JOptionPane.INFORMATION_MESSAGE);
		
	}
	
	private void viewappiontment() {
		StringBuilder ap=new StringBuilder();
		
		for (Appointment apt:appointments) {
			ap.append("Date: ").append(dateFormat.format(apt.getdate())).append(", Time: ")
			.append(apt.gettime()).append(", Customer: ").
			append(apt.getcustomer().getname()).append(", Service: ")
			.append(apt.getservice().getname()).append("\n");
		}
		JOptionPane.showMessageDialog(null, ap.toString(),"View Appointment ",JOptionPane.INFORMATION_MESSAGE);
		
	}
	
	  private void loadData() {
	        // Load existing data from files into lists
	        loadAppointmentsFromFile();
	        loadCustomersFromFile();
	        loadServicesFromFile() ;

	        // Display loaded data in the output area
	    //    displayAppointments();
	    }

	    private void loadAppointmentsFromFile() {
	        try (BufferedReader reader = new BufferedReader(new FileReader(appointmentFile))) {
	            String line;
	            while ((line = reader.readLine()) != null) {
	                String[] parts = line.split(",");
	                if (parts.length == 3) {
	                    String customerName = parts[0].trim();
	                    String serviceName = parts[1].trim();
	                    String dateString = parts[2].trim();
	                    Date date = parseDate(dateString);
	                    Customer customer = findCustomerByName(customerName);
	                    Service service = findServiceByName(serviceName);
	                    if (customer != null && service != null) {
	                        Appointment appointment = new Appointment(customer, service, date);
	                        appointments.add(appointment);
	                    }
	                }
	            }
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    private void loadCustomersFromFile() {
	        try (BufferedReader reader = new BufferedReader(new FileReader(customerFile))) {
	            String line;
	            while ((line = reader.readLine()) != null) {
	                String[] parts = line.split(",");
	                if (parts.length == 3) {
	                    String customerName = parts[0].trim();
	                    String phoneNumber = parts[1].trim();
	                    String membershipType = parts[2].trim();
	                    Customer customer = new Customer(customerName, phoneNumber, membershipType);
	                    customers.add(customer);
	                }
	            }
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	    
	    private void loadServicesFromFile() {
	        try (BufferedReader reader = new BufferedReader(new FileReader(serviceFile))) {
	            String line;
	            while ((line = reader.readLine()) != null) {
	                String[] parts = line.split(",");
	                if (parts.length == 3) {
	                    String Name = parts[0].trim();
	                    String duration = parts[1].trim();
	                    String price = parts[2].trim();
	                    double s= Double.parseDouble(price);
	                    
	                    Service service = new Service(Name, duration, s);
	                    services.add(service);
	                }
	            }
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    private Date parseDate(String dateString) {
	        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
	        try {
	            return dateFormat.parse(dateString);
	        } catch (ParseException e) {
	            e.printStackTrace();
	        }
	        return null;
	    }

	    private Customer findCustomerByName(String name) {
	        for (Customer customer : customers) {
	            if (customer.getname().equalsIgnoreCase(name.trim())) {
	                return customer;
	            }
	        }
	        return null;
	    }

	    private Service findServiceByName(String name) {
	        for (Service service : services) {
	            if (service.getname().equalsIgnoreCase(name.trim())) {
	                return service;
	            }
	        }
	        return null;
	    }

	
	
	public static void main (String [] args) {
		
		
		BeautySalonGUI G= new BeautySalonGUI();
		
		
		
	
	}
	
	
	
}
