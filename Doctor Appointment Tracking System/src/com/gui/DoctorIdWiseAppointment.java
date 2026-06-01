package com.gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableModel;

import com.dbtask.DbConnection;

import net.proteanit.sql.DbUtils;

import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class DoctorIdWiseAppointment extends JFrame implements ItemListener {

	private JPanel contentPane;
	private JComboBox cmbdoctorid;
	private JTable table;


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DoctorIdWiseAppointment frame = new DoctorIdWiseAppointment();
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
	
	public void showDoctorId()  // method for show  course name in combo box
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
				String doctorid=rs.getString("doctor_id");
				
				cmbdoctorid.addItem(doctorid); 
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
	
	
	
	public DoctorIdWiseAppointment() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 859, 665);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Doctors Id Wise Appointment");
		lblNewLabel.setBackground(Color.WHITE);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblNewLabel.setBounds(224, 27, 392, 34);
		contentPane.add(lblNewLabel);
		
		cmbdoctorid = new JComboBox();
		cmbdoctorid.setModel(new DefaultComboBoxModel(new String[] {"Select Id"}));
		cmbdoctorid.setFont(new Font("Tahoma", Font.PLAIN, 16));
		cmbdoctorid.addItemListener(this);
		cmbdoctorid.setBounds(72, 132, 313, 34);
		showDoctorId();
		
		contentPane.add(cmbdoctorid);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(72, 177, 696, 312);
		contentPane.add(scrollPane);
		
		table = new JTable();
		JTableHeader header=table.getTableHeader(); 
		header.setFont(new Font("Tahoma",Font.PLAIN,16));
		table.setFont(new Font("Tahoma", Font.PLAIN, 14));

		scrollPane.setViewportView(table);
		
		
	}

	@Override
	public void itemStateChanged(ItemEvent e) {
		// TODO Auto-generated method stub
		int state=e.getStateChange();
		//System.out.println(state);
		if(state==1)
		{
			String doctorid=(String)cmbdoctorid.getSelectedItem();
			String sql="select appointmentno,  patientname, age, problem, appointmentmode, patientvisit from patient_appointment  where doctorid=?";
			
			Connection con=DbConnection.createConnection();
			PreparedStatement ps=null;
			ResultSet rs=null;
			
			try {
				
				ps=con.prepareStatement(sql);
				
				ps.setString(1, doctorid);
				
				rs=ps.executeQuery();
				
				TableModel model=DbUtils.resultSetToTableModel(rs);
				table.setModel(model);
				
			
				
				
			
				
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
	

	}