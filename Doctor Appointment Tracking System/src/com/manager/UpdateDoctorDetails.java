package com.manager;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import com.dbtask.DbConnection;

import java.awt.Color;
import javax.swing.JComboBox;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;

public class UpdateDoctorDetails extends JFrame implements ActionListener, ItemListener {

	private JPanel contentPane;
	private JTextField txtemail;
	private JTextField txtphone;
	private JTextField txtday;
	private JTextField txttime;
	private JComboBox cmbdoctorid ;
	private JLabel lblNewLabel_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UpdateDoctorDetails frame = new UpdateDoctorDetails();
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
		
		String select_query="select * from doctor_details";
		try {
			ps=con.prepareStatement(select_query); // to compile by dbms
			rs=ps.executeQuery();
			
			while(rs.next())
			{
				String doctorid=rs.getString("doctor_id"); 
				
				cmbdoctorid.addItem(doctorid); // for add data in combobox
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

	
	public UpdateDoctorDetails() {
		setBackground(new Color(255, 255, 196));
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 673, 548);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		cmbdoctorid = new JComboBox();
		cmbdoctorid.addItemListener(this);
		cmbdoctorid.setModel(new DefaultComboBoxModel(new String[] {"Select Doctor Id"}));
		cmbdoctorid.setFont(new Font("Tahoma", Font.PLAIN, 16));
		cmbdoctorid.setBounds(274, 189, 281, 29);
		showId();
		contentPane.add(cmbdoctorid);
		
		JLabel lblNewLabel = new JLabel("Doctor Id:-");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel.setBounds(92, 191, 105, 27);
		contentPane.add(lblNewLabel);
		
		JLabel lblemail = new JLabel("Email:-");
		lblemail.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblemail.setBounds(92, 229, 94, 29);
		contentPane.add(lblemail);
		
		txtemail = new JTextField();
		txtemail.setBackground(Color.LIGHT_GRAY);
		txtemail.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtemail.setBounds(274, 231, 281, 28);
		contentPane.add(txtemail);
		txtemail.setColumns(10);
		
		JLabel lblphone = new JLabel("Phone:-");
		lblphone.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblphone.setBounds(92, 279, 94, 29);
		contentPane.add(lblphone);
		
		txtphone = new JTextField();
		txtphone.setBackground(Color.LIGHT_GRAY);
		txtphone.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtphone.setBounds(274, 281, 281, 28);
		contentPane.add(txtphone);
		txtphone.setColumns(10);
		
		JLabel lblday = new JLabel("Days:-");
		lblday.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblday.setBounds(92, 337, 69, 29);
		contentPane.add(lblday);
		
		txtday = new JTextField();
		txtday.setBackground(Color.LIGHT_GRAY);
		txtday.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtday.setBounds(274, 339, 281, 28);
		contentPane.add(txtday);
		txtday.setColumns(10);
		
		JLabel lbltiming = new JLabel("Timing:-");
		lbltiming.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lbltiming.setBounds(92, 388, 116, 29);
		contentPane.add(lbltiming);
		
		txttime = new JTextField();
		txttime.setBackground(Color.LIGHT_GRAY);
		txttime.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txttime.setBounds(274, 390, 281, 29);
		contentPane.add(txttime);
		txttime.setColumns(10);
		
		JButton btnupdate = new JButton("Update");
		btnupdate.setBackground(Color.RED);
		btnupdate.setFont(new Font("Calibri", Font.BOLD, 25));
		btnupdate.setBounds(476, 466, 137, 36);
		btnupdate.addActionListener(this);
		contentPane.add(btnupdate);
		
		lblNewLabel_1 = new JLabel("Update the Doctor Details...");
		lblNewLabel_1.setFont(new Font("Calibri", Font.BOLD, 26));
		lblNewLabel_1.setBounds(92, 83, 378, 36);
		contentPane.add(lblNewLabel_1);

		
	}

	@Override
	public void itemStateChanged(ItemEvent e) {
		// TODO Auto-generated method stub
		int state=e.getStateChange();
		//System.out.println(state);
		if(state==1)
		{
			String doctorid=(String)cmbdoctorid.getSelectedItem();
			String sql="select * from doctor_details where doctor_id=?";
			
			Connection con=DbConnection.createConnection();
			PreparedStatement ps=null;
			ResultSet rs=null;
			
			try {
				
				ps=con.prepareStatement(sql);
				
				ps.setString(1, doctorid);
				rs=ps.executeQuery();
				
				rs.next();
				
				String email=rs.getString("email");
				String phone=rs.getString("phone");
				String day=rs.getString("days");
				String time=rs.getString("timing");
				
				

				txtemail.setText(email);
				txtphone.setText(phone);
				txtday.setText(day);
				txttime.setText(time);
				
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
		String doctorid=(String)cmbdoctorid.getSelectedItem();
		String email=txtemail.getText();
		String phone=txtphone.getText();
		String day=txtday.getText();
		String time=txttime.getText();
		
		
		if(doctorid.equalsIgnoreCase("Select Doctor Id ") || email.isEmpty()|| phone.isEmpty()||day.isEmpty()||time.isEmpty())
		{
			JOptionPane.showMessageDialog(this, "Please Fill the valid data");
		}
		else
		{
			String updateQuery="update doctor_details set email=?,phone=?,days=?,timing=? where doctor_id=?";
			Connection con=DbConnection.createConnection();
			PreparedStatement ps=null;
			
			try {
				ps=con.prepareStatement(updateQuery);
				ps.setString(1, email);
				ps.setString(2, phone);
				ps.setString(3, day);
				ps.setString(4, time);
				ps.setString(5, doctorid);
				
				
				int status=ps.executeUpdate();
				if(status>0)
				{
					JOptionPane.showMessageDialog(this,doctorid+"Doctor details are updated Successfully");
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