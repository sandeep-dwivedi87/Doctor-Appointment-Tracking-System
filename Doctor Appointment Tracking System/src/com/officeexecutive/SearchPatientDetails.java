package com.officeexecutive;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import com.dbtask.DbConnection;

import java.awt.Color;
import javax.swing.JComboBox;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;

public class SearchPatientDetails extends JFrame implements ActionListener {

	private JPanel contentPane;
	private JTextField txtno;
	private JTextField txtname;
	private JTextField txtage;
	private JTextField txtproblem;
	private JTextField txtdoctorid;
	private JTextField txtdate;
	private JTextField txtpatientvisit;
	private JButton btngo;
	private JLabel lblNewLabel;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SearchPatientDetails frame = new SearchPatientDetails();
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
	public SearchPatientDetails() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 628, 551);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblno = new JLabel("Appointment No:-");
		lblno.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblno.setBounds(37, 113, 170, 29);
		contentPane.add(lblno);
		
		txtno = new JTextField();
		txtno.setBackground(Color.LIGHT_GRAY);
		txtno.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtno.setBounds(240, 115, 194, 28);
		contentPane.add(txtno);
		txtno.setColumns(10);
		
		JLabel lblpatientname = new JLabel("Patient Name:-");
		lblpatientname.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblpatientname.setBounds(37, 207, 147, 34);
		contentPane.add(lblpatientname);
		
		txtname = new JTextField();
		txtname.setBackground(Color.LIGHT_GRAY);
		txtname.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtname.setBounds(238, 209, 194, 31);
		contentPane.add(txtname);
		txtname.setColumns(10);
		
		JLabel lblage = new JLabel("Age:-");
		lblage.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblage.setBounds(38, 252, 123, 29);
		contentPane.add(lblage);
		
		txtage = new JTextField();
		txtage.setBackground(Color.LIGHT_GRAY);
		txtage.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtage.setBounds(238, 254, 196, 28);
		contentPane.add(txtage);
		txtage.setColumns(10);
		
		JLabel lbldoctorid = new JLabel("Doctor Id:-");
		lbldoctorid.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lbldoctorid.setBounds(38, 305, 116, 29);
		contentPane.add(lbldoctorid);
		
		txtdoctorid = new JTextField();
		txtdoctorid.setBackground(Color.LIGHT_GRAY);
		txtdoctorid.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtdoctorid.setBounds(238, 305, 196, 30);
		contentPane.add(txtdoctorid);
		txtdoctorid.setColumns(10);
		
		JLabel lblapointmentdate = new JLabel("Appointment Date:-");
		lblapointmentdate.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblapointmentdate.setBounds(38, 358, 181, 34);
		contentPane.add(lblapointmentdate);
		
		txtdate = new JTextField();
		txtdate.setBackground(Color.LIGHT_GRAY);
		txtdate.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtdate.setBounds(238, 361, 196, 33);
		contentPane.add(txtdate);
		txtdate.setColumns(10);
		
		JLabel lblproblem = new JLabel("Problem:-");
		lblproblem.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblproblem.setBounds(38, 403, 123, 29);
		contentPane.add(lblproblem);
		
		txtproblem = new JTextField();
		txtproblem.setBackground(Color.LIGHT_GRAY);
		txtproblem.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtproblem.setBounds(238, 405, 196, 28);
		contentPane.add(txtproblem);
		txtproblem.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Patient Visit:-");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(38, 443, 181, 29);
		contentPane.add(lblNewLabel_1);
		
		txtpatientvisit = new JTextField();
		txtpatientvisit.setBackground(Color.LIGHT_GRAY);
		txtpatientvisit.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtpatientvisit.setBounds(238, 445, 206, 28);
		contentPane.add(txtpatientvisit);
		txtpatientvisit.setColumns(10);
		
		btngo = new JButton("Search");
		btngo.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btngo.setBounds(325, 154, 109, 29);
		btngo.addActionListener(this);
		contentPane.add(btngo);
		
		lblNewLabel = new JLabel(" Patient Details ...");
		lblNewLabel.setFont(new Font("Calibri", Font.BOLD, 30));
		lblNewLabel.setForeground(Color.BLUE);
		lblNewLabel.setBounds(38, 47, 330, 68);
		contentPane.add(lblNewLabel);


		
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		String text=e.getActionCommand();
		String appointmentno=txtno.getText();
		String sql="select * from patient_appointment where appointmentno=?";
		if(text.equalsIgnoreCase("Go")) 
		{ 
		Connection con=DbConnection.createConnection();
		PreparedStatement ps=null;
		ResultSet rs=null;
		try {
			ps=con.prepareStatement(sql);
			ps.setString(1, appointmentno);
			rs=ps.executeQuery();
			if(rs.next())
			{
				String name=rs.getString("patientname");
				String age=rs.getString("age");
				String doctorid=rs.getString("doctorid");
				String appointmentdate=rs.getString("appointmentdate");
				String problem=rs.getString("problem");
				String patientvisit=rs.getString("patientvisit");
				
				txtname.setText(name);
				txtage.setText(age);
				txtdoctorid.setText(doctorid);
				txtdate.setText(appointmentdate);
				txtproblem.setText(problem);
				txtpatientvisit.setText(patientvisit);
			}else {
				JOptionPane.showMessageDialog(this, "patient are not matched ");
			}
			
		}catch(SQLException se) {
			se.printStackTrace();
		}
		}

	}

}