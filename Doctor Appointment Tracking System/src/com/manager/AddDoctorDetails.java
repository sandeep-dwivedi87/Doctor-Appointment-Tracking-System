package com.manager;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.dbtask.DbConnection;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JRadioButton;
import javax.swing.JButton;
import javax.swing.ButtonGroup;
import java.sql.*;

public class AddDoctorDetails extends JFrame implements ActionListener{

	private JPanel contentPane;
	private JTextField txtfirstname;
	private JTextField txtmiddlename;
	private JTextField txtlastname;
	private JTextField txtemail;
	private JTextField txtphone;
	private JTextField txtday;
	private JTextField txttime;
	private JTextField txtqualification;
	private JTextField txtfield;
	private JTextField txtexperience;
	private JTextArea txtaddress;
	
	private JRadioButton rdmale,rdfemale;
	private final ButtonGroup buttonGroup = new ButtonGroup();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddDoctorDetails frame = new AddDoctorDetails();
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
	public AddDoctorDetails() {
		setBackground(new Color(240, 240, 240));
		setTitle("Add Doctor");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 696, 733);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblfirstname = new JLabel("First Name:-");
		lblfirstname.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblfirstname.setBounds(118, 160, 118, 29);
		contentPane.add(lblfirstname);
		
		txtfirstname = new JTextField();
		txtfirstname.setBackground(Color.LIGHT_GRAY);
		txtfirstname.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtfirstname.setBounds(286, 162, 225, 28);
		contentPane.add(txtfirstname);
		txtfirstname.setColumns(10);
		
		JLabel lblmiddlename = new JLabel("Middle Name:-");
		lblmiddlename.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblmiddlename.setBounds(118, 212, 135, 29);
		contentPane.add(lblmiddlename);
		
		txtmiddlename = new JTextField();
		txtmiddlename.setBackground(Color.LIGHT_GRAY);
		txtmiddlename.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtmiddlename.setBounds(286, 202, 225, 28);
		contentPane.add(txtmiddlename);
		txtmiddlename.setColumns(10);
		
		JLabel lbllastname = new JLabel("Last Name:-");
		lbllastname.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lbllastname.setBounds(118, 252, 135, 29);
		contentPane.add(lbllastname);
		
		txtlastname = new JTextField();
		txtlastname.setBackground(Color.LIGHT_GRAY);
		txtlastname.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtlastname.setBounds(286, 241, 225, 28);
		contentPane.add(txtlastname);
		txtlastname.setColumns(10);
		
		txtemail = new JTextField();
		txtemail.setBackground(Color.LIGHT_GRAY);
		txtemail.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtemail.setBounds(286, 373, 225, 28);
		contentPane.add(txtemail);
		txtemail.setColumns(10);
		
		JLabel lblphone = new JLabel("Phone:-");
		lblphone.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblphone.setBounds(118, 332, 94, 29);
		contentPane.add(lblphone);
		
		txtphone = new JTextField();
		txtphone.setBackground(Color.LIGHT_GRAY);
		txtphone.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtphone.setBounds(286, 334, 225, 28);
		contentPane.add(txtphone);
		txtphone.setColumns(10);
		
		txtaddress = new JTextArea();
		txtaddress.setBackground(Color.LIGHT_GRAY);
		txtaddress.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtaddress.setBounds(286, 294, 225, 29);
		contentPane.add(txtaddress);
		
		JLabel lblgender = new JLabel("Gender:-");
		lblgender.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblgender.setBounds(118, 614, 94, 29);
		contentPane.add(lblgender);
		
		rdmale = new JRadioButton("Male");
		buttonGroup.add(rdmale);
		rdmale.setBackground(Color.LIGHT_GRAY);
		rdmale.setFont(new Font("Tahoma", Font.PLAIN, 16));
		rdmale.setBounds(296, 616, 97, 29);
		contentPane.add(rdmale);
		
		rdfemale = new JRadioButton("Female");
		buttonGroup.add(rdfemale);
		rdfemale.setBackground(Color.LIGHT_GRAY);
		rdfemale.setFont(new Font("Tahoma", Font.PLAIN, 16));
		rdfemale.setBounds(408, 617, 103, 27);
		contentPane.add(rdfemale);
		
		JLabel lblday = new JLabel("Days:-");
		lblday.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblday.setBounds(113, 502, 69, 29);
		contentPane.add(lblday);
		
		txtday = new JTextField();
		txtday.setBackground(Color.LIGHT_GRAY);
		txtday.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtday.setBounds(286, 504, 225, 28);
		contentPane.add(txtday);
		txtday.setColumns(10);
		
		JLabel lbltiming = new JLabel("Timing:-");
		lbltiming.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lbltiming.setBounds(118, 454, 97, 29);
		contentPane.add(lbltiming);
		
		txttime = new JTextField();
		txttime.setBackground(Color.LIGHT_GRAY);
		txttime.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txttime.setBounds(286, 456, 225, 29);
		contentPane.add(txttime);
		txttime.setColumns(10);
		
		JLabel lblqualification = new JLabel("Qualification:-");
		lblqualification.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblqualification.setBounds(118, 414, 135, 29);
		contentPane.add(lblqualification);
		
		txtqualification = new JTextField();
		txtqualification.setBackground(Color.LIGHT_GRAY);
		txtqualification.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtqualification.setBounds(286, 416, 225, 29);
		contentPane.add(txtqualification);
		txtqualification.setColumns(10);
		
		JLabel lblfield = new JLabel("Field:-");
		lblfield.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblfield.setBounds(118, 574, 118, 29);
		contentPane.add(lblfield);
		
		txtfield = new JTextField();
		txtfield.setBackground(Color.LIGHT_GRAY);
		txtfield.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtfield.setBounds(286, 576, 225, 28);
		contentPane.add(txtfield);
		txtfield.setColumns(10);
		
		JLabel lblexperience = new JLabel("Experience:-");
		lblexperience.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblexperience.setBounds(113, 534, 114, 29);
		contentPane.add(lblexperience);
		
		txtexperience = new JTextField();
		txtexperience.setBackground(Color.LIGHT_GRAY);
		txtexperience.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtexperience.setBounds(286, 536, 225, 29);
		contentPane.add(txtexperience);
		txtexperience.setColumns(10);
		
		JButton btnsubmit = new JButton("Submit");
		btnsubmit.setBackground(new Color(255, 166, 166));
		btnsubmit.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnsubmit.setBounds(395, 651, 135, 38);
		contentPane.add(btnsubmit);
		
		JLabel lblNewLabel = new JLabel("Add All the Doctor details here:-");
		lblNewLabel.setForeground(Color.BLUE);
		lblNewLabel.setFont(new Font("Calibri", Font.BOLD, 22));
		lblNewLabel.setBounds(118, 56, 335, 52);
		contentPane.add(lblNewLabel);
		
		JLabel lbladdress = new JLabel("Address:-");
		lbladdress.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lbladdress.setBounds(118, 292, 94, 29);
		contentPane.add(lbladdress);
		
		JLabel lblemail = new JLabel("Email:-");
		lblemail.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblemail.setBounds(128, 368, 94, 29);
		contentPane.add(lblemail);
		btnsubmit.addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		Connection con=DbConnection.createConnection();
		String firstname=txtfirstname.getText().trim();
		String middlename=txtmiddlename.getText().trim();
		String lastname=txtlastname.getText().trim();
		String address=txtaddress.getText().trim();
		String email=txtemail.getText().trim();
		String gender=rdmale.getText().trim();
		String phone=txtphone.getText().trim();
		String days=txtday.getText().trim();
		String time=txttime.getText().trim();
		String qualification=txtqualification.getText().trim();
		String field=txtfield.getText().trim();
		String experience=txtexperience.getText().trim();
		if(firstname.isEmpty()||lastname.isEmpty()||address.isEmpty()||email.isEmpty()||
				gender.isEmpty()||phone.isEmpty()||days.isEmpty()||time.isEmpty()||qualification.isEmpty()||field.isEmpty()||experience.isEmpty())
		{
			JOptionPane.showMessageDialog(this,"Please Fill correct enformation");
		}
		else 
		{
			try {
			//Connection con=DBConnection.createConnection();
			PreparedStatement ps=null;
			String query="insert into doctor_details(first_name,middle_name,last_name,address,email,gender,phonenumber,days,timing,qualification,field,experience)values(?,?,?,?,?,?,?,?,?,?,?,?)";
			
			ps=con.prepareStatement(query);
			ps.setString(1, firstname);
			ps.setString(2, middlename);
			ps.setString(3, lastname);
			ps.setString(4, address);
			ps.setString(5, email);
			ps.setString(6, gender);
			ps.setString(7, phone);
			ps.setString(8, days);
			ps.setString(9, time);
			ps.setString(10, qualification);
			ps.setString(11, field);
			ps.setString(12, experience);
			
			int status=ps.executeUpdate();
			if(status>0)
			{
				JOptionPane.showMessageDialog(this, "Details  added successfully");
			}
			
			
			}
			catch(SQLException se)
			{
				se.printStackTrace();
			}
		}
		
		
		
		
		
		
	}
}