package com.officeexecutive;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.dbtask.DbConnection;
import com.toedter.calendar.JDateChooser;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import java.sql.*;

public class Patient_Appointment extends JFrame implements ActionListener,ItemListener {

	private JPanel contentPane;
	private JTextField txtno;
	private JTextField txtname;
	private JTextField txtage;
	private JTextField txtproblem;
	private JTextField txtappointmentmode;
	private JTextField txtpatientvisit;
	private JComboBox cmbdoctorid;
	
	private JDateChooser dateChooser;
	private JDateChooser dateChooser_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Patient_Appointment frame = new Patient_Appointment();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	
	public void showDoctorId()  // for show the course name in combo box
	{
		Connection con=DbConnection.createConnection();
		PreparedStatement ps=null;
		ResultSet rs=null;
		
		String select_query="select * from doctor_details";
		try {
			ps=con.prepareStatement(select_query); 
			rs=ps.executeQuery();
			
			while(rs.next())
			{
				String id=rs.getString("doctor_id"); 
				cmbdoctorid.addItem(id); 
			}
		}
		catch(SQLException se)
		{
			se.printStackTrace();
			
		}
		finally {
			
			try {
			if(ps!=null)
				ps.close();
			if(con!=null)
				con.close();
			}
			catch(SQLException se)
			{
				se.printStackTrace();
			}
		}
	}

	
	
	public Patient_Appointment() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 765, 703);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lbldate = new JLabel("Date:-");
		lbldate.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lbldate.setBounds(93, 192, 84, 21);
		contentPane.add(lbldate);
		
	 dateChooser = new JDateChooser();
	 dateChooser.setBackground(Color.LIGHT_GRAY);
		dateChooser.setBounds(330, 179, 227, 34);
		contentPane.add(dateChooser);
		
		JLabel lblapointmentdate = new JLabel("Appointment Date:-");
		lblapointmentdate.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblapointmentdate.setBounds(93, 239, 181, 34);
		contentPane.add(lblapointmentdate);
		
		dateChooser_1 = new JDateChooser();
		dateChooser_1.setBackground(Color.LIGHT_GRAY);
		dateChooser_1.setBounds(330, 239, 227, 34);
		contentPane.add(dateChooser_1);
		
		JLabel lblno = new JLabel("Appointment No:-");
		lblno.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblno.setBounds(93, 339, 170, 29);
		contentPane.add(lblno);
		
		txtno = new JTextField();
		txtno.setBackground(Color.LIGHT_GRAY);
		txtno.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtno.setBounds(330, 361, 227, 28);
		contentPane.add(txtno);
		txtno.setColumns(10);
		
		JLabel lbldoctorid = new JLabel("Doctor Id:-");
		lbldoctorid.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lbldoctorid.setBounds(93, 300, 147, 29);
		contentPane.add(lbldoctorid);
		
		cmbdoctorid = new JComboBox();
		cmbdoctorid.setBackground(Color.LIGHT_GRAY);
		cmbdoctorid.addItemListener(this);
		cmbdoctorid.setFont(new Font("Tahoma", Font.PLAIN, 16));
		cmbdoctorid.setBounds(330, 302, 227, 29);
		showDoctorId();
		contentPane.add(cmbdoctorid);
		
		JLabel lblpatientname = new JLabel("Patient Name:-");
		lblpatientname.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblpatientname.setBounds(93, 398, 147, 34);
		contentPane.add(lblpatientname);
		
		txtname = new JTextField();
		txtname.setBackground(Color.LIGHT_GRAY);
		txtname.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtname.setBounds(330, 400, 227, 31);
		contentPane.add(txtname);
		txtname.setColumns(10);
		
		JLabel lblage = new JLabel("Age:-");
		lblage.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblage.setBounds(93, 457, 123, 29);
		contentPane.add(lblage);
		
		txtage = new JTextField();
		txtage.setBackground(Color.LIGHT_GRAY);
		txtage.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtage.setBounds(330, 459, 227, 28);
		contentPane.add(txtage);
		txtage.setColumns(10);
		
		JLabel lblproblem = new JLabel("Problem:-");
		lblproblem.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblproblem.setBounds(93, 511, 123, 29);
		contentPane.add(lblproblem);
		
		txtproblem = new JTextField();
		txtproblem.setBackground(Color.LIGHT_GRAY);
		txtproblem.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtproblem.setBounds(330, 499, 227, 28);
		contentPane.add(txtproblem);
		txtproblem.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("Appointment Mode:-");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel.setBounds(93, 549, 181, 21);
		contentPane.add(lblNewLabel);
		
		txtappointmentmode = new JTextField();
		txtappointmentmode.setBackground(Color.LIGHT_GRAY);
		txtappointmentmode.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtappointmentmode.setBounds(330, 547, 227, 29);
		contentPane.add(txtappointmentmode);
		txtappointmentmode.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Patient Visit:-");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(111, 595, 181, 29);
		contentPane.add(lblNewLabel_1);
		
		txtpatientvisit = new JTextField();
		txtpatientvisit.setBackground(Color.LIGHT_GRAY);
		txtpatientvisit.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtpatientvisit.setBounds(330, 597, 227, 28);
		contentPane.add(txtpatientvisit);
		txtpatientvisit.setColumns(10);
		
		JButton btnsubmit = new JButton("Submit");
		btnsubmit.setForeground(Color.RED);
		btnsubmit.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnsubmit.setBounds(434, 636, 123, 21);
		btnsubmit.addActionListener(this);
		contentPane.add(btnsubmit);
		
		JLabel lblNewLabel_2 = new JLabel("Patient Appointment Details...");
		lblNewLabel_2.setForeground(Color.BLUE);
		lblNewLabel_2.setFont(new Font("Calibri", Font.BOLD, 30));
		lblNewLabel_2.setBounds(111, 56, 431, 73);
		contentPane.add(lblNewLabel_2);
	}

	@Override
	public void itemStateChanged(ItemEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		Connection con=DbConnection.createConnection();
		String appointmentno=txtno.getText().trim();
		String doctorid=(String)cmbdoctorid.getSelectedItem(); // fetch data from combobox
		String name=txtname.getText().trim();
		String age=txtage.getText().trim();
		String problem=txtproblem.getText().trim();
		String mode=txtappointmentmode.getText().trim();
		String patientvisit=txtpatientvisit.getText().trim();
		 
		 
		java.util.Date date=dateChooser.getDate();
		 java.util.Date dateChooser_1=dateChooser.getDate();
		 
		 if(appointmentno.isEmpty()||name.isEmpty() || age.isEmpty()||problem.isEmpty()|| mode.isEmpty()||patientvisit.isEmpty() || date==null||dateChooser_1==null)
		 {
			 JOptionPane.showMessageDialog(this, "Please select the valid value");
		 }
		 else
		 {
		 long dt=date.getTime(); 
		 long dt1=dateChooser_1.getTime();
		 System.out.println(dt);
		 
		 java.sql.Date sqlDate=new java.sql.Date(dt);
		 java.sql.Date sqlDate1=new java.sql.Date(dt1);
		 System.out.println(sqlDate);
		 
		 
		 PreparedStatement ps=null;
		 try {
			 String insert_query="insert into patient_appointment(date, appointmentdate, appointmentno, doctor_id, patientname, age, problem, appointmentmode, patientvisit)values(?,?,?,?,?,?,?,?,?)";
			 ps=con.prepareStatement(insert_query);
			 ps.setDate(1, sqlDate);
			 ps.setDate(2, sqlDate1);
			 ps.setString(3, appointmentno);
			 ps.setString(4, doctorid);
			 ps.setString(5, name);
			 ps.setString(6, age);
			 ps.setString(7, problem);
			 ps.setString(8, mode);
			 ps.setString(9, patientvisit);
			 
			 int status=ps.executeUpdate();
			 if(status>0)
			 {
				 JOptionPane.showMessageDialog(this, "Appointment are added successfully");
			 }
		 }
		 catch(SQLException se)
		 {
			 se.printStackTrace();
		 }
		 
		 
		 }
	}
}
