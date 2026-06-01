package com.officeexecutive;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.dbtask.DbConnection;

import java.awt.Color;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;

public class UpdatePatientDetails extends JFrame implements ActionListener, ItemListener {

	private JPanel contentPane;
	private JTextField txtvisit;
	private JComboBox cmbappointmentno;
	private String patientvisit;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UpdatePatientDetails frame = new UpdatePatientDetails();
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
	

	public void showId()  
	{
		Connection con=DbConnection.createConnection();
		PreparedStatement ps=null;
		ResultSet rs=null;
		
		String select_query="select * from patient_appointment";
		try {
			ps=con.prepareStatement(select_query); // to compile by dbms
			rs=ps.executeQuery();
			
			while(rs.next())
			{
				String appointmentno=rs.getString("appointmentno"); 
				
				cmbappointmentno.addItem(appointmentno); // it is used to add item in combobox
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
	
	
	public UpdatePatientDetails() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 520, 333);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		cmbappointmentno = new JComboBox();
		cmbappointmentno.addItemListener(this);
		cmbappointmentno.setFont(new Font("Calibri", Font.BOLD, 16));
		cmbappointmentno.setModel(new DefaultComboBoxModel(new String[] {" Appointment No."}));
		cmbappointmentno.setBounds(232, 99, 232, 36);
		showId();
		contentPane.add(cmbappointmentno);
		
		JLabel lblpatientvisit = new JLabel("Patient Visit Status:-");
		lblpatientvisit.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblpatientvisit.setBounds(20, 170, 198, 26);
		contentPane.add(lblpatientvisit);
		
		txtvisit = new JTextField();
		txtvisit.setBackground(Color.LIGHT_GRAY);
		txtvisit.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtvisit.setBounds(239, 172, 225, 27);
		contentPane.add(txtvisit);
		txtvisit.setColumns(10);
		
		JButton btnupdate = new JButton("Update");
		btnupdate.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnupdate.setBounds(333, 210, 122, 26);
		btnupdate.addActionListener(this);
		contentPane.add(btnupdate);
		
		lblNewLabel = new JLabel("Select Appoinment no.:-");
		lblNewLabel.setFont(new Font("Calibri", Font.BOLD, 19));
		lblNewLabel.setBounds(23, 108, 153, 27);
		contentPane.add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Patient Status...");
		lblNewLabel_1.setForeground(Color.BLUE);
		lblNewLabel_1.setFont(new Font("Calibri", Font.BOLD, 30));
		lblNewLabel_1.setBounds(33, 28, 198, 36);
		contentPane.add(lblNewLabel_1);
	}

	@Override
	public void itemStateChanged(ItemEvent e) {
		// TODO Auto-generated method stub
		int state=e.getStateChange();
		//System.out.println(state);
		if(state==1)
		{
			String appointmentno=(String)cmbappointmentno.getSelectedItem();
			String sql="select * from patient_appointment where appointmentno=?";
			
			Connection con=DbConnection.createConnection();
			PreparedStatement ps=null;
			ResultSet rs=null;
			
			try {
				
				ps=con.prepareStatement(sql);
				
				ps.setString(1, appointmentno);
				rs=ps.executeQuery();
				
				rs.next();
				
				String patientvisit=rs.getString("patientvisit");
				
				

				txtvisit.setText(patientvisit);
				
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
				if(rs!=null)
					rs.close();
				}
				catch(SQLException se)
				{
					se.printStackTrace();
				}
			}
			
		}
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		String appointmentno=(String)cmbappointmentno.getSelectedItem();
		String patientvisit=txtvisit.getText();
		
		
		if(appointmentno.equalsIgnoreCase("Select Appointment No ") || patientvisit.isEmpty())
		{
			JOptionPane.showMessageDialog(this, "Please select/fill the valid data");
		}
		else
		{
			String updateQuery="update patient_appointment set patientvisit=? where appointmentno=?";
			Connection con=DbConnection.createConnection();
			PreparedStatement ps=null;
			
			try {
				ps=con.prepareStatement(updateQuery);
				ps.setString(1, patientvisit);
				ps.setString(2, appointmentno);
				
				
				int status=ps.executeUpdate();
				if(status>0)
				{
					JOptionPane.showMessageDialog(this,appointmentno+"  Appointment updated successfully");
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
	}

}