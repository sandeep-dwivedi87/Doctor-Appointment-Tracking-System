package com.gui;

import java.awt.EventQueue;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableModel;

import com.dbtask.DbConnection;

import net.proteanit.sql.DbUtils;

import java.awt.Color;

public class Doctor_Details extends JFrame {

	private JPanel contentPane;
	private JTable table;


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Doctor_Details frame = new Doctor_Details();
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
	
	
	public void showDoctor()
	{
		
		
		String sql="select * from doctor_details";
		Connection con=DbConnection.createConnection();
		PreparedStatement ps=null;
		ResultSet rs=null;
		
		try {
			ps=con.prepareStatement(sql);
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
	
	
	
	public Doctor_Details() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 895, 560);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblalldoctors = new JLabel(" Doctors List");
		lblalldoctors.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblalldoctors.setBounds(319, 24, 169, 47);
		contentPane.add(lblalldoctors);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 110, 893, 356);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.setForeground(new Color(255, 0, 0));
		JTableHeader header=table.getTableHeader(); 
		header.setFont(new Font("Tahoma",Font.PLAIN,16));
				
		showDoctor(); 
		// to show the table in Doctor Details
		
		scrollPane.setViewportView(table);
	}

}