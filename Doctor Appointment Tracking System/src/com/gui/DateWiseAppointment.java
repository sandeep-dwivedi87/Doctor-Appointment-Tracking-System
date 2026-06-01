package com.gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableModel;

import com.dbtask.DbConnection;
import com.dbtask.DbConnection;
import com.toedter.calendar.JDateChooser;

import net.proteanit.sql.DbUtils;

import javax.swing.JScrollPane;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTable;
import java.awt.Color;

public class DateWiseAppointment extends JFrame implements ActionListener {

	private JPanel contentPane;
	private JTextField txtdatewise;
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DateWiseAppointment frame = new DateWiseAppointment();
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
	public DateWiseAppointment() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 907, 703);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBackground(Color.WHITE);
		scrollPane.setBounds(61, 254, 758, 281);
		contentPane.add(scrollPane);
		
		table = new JTable();
		JTableHeader header=table.getTableHeader();
		header.setFont(new Font("Tahoma",Font.PLAIN,16));
		table.setFont(new Font("Tahoma", Font.PLAIN, 14));
		scrollPane.setViewportView(table);
		
		JLabel lbldatewise = new JLabel("Apointment Date:-");
		lbldatewise.setFont(new Font("Calibri", Font.BOLD, 19));
		lbldatewise.setBounds(84, 142, 176, 21);
		contentPane.add(lbldatewise);
		
		JLabel lblNewLabel = new JLabel("Date Wise Appointment ");
		lblNewLabel.setFont(new Font("Yu Gothic", Font.BOLD, 25));
		lblNewLabel.setBounds(272, 47, 302, 36);
		contentPane.add(lblNewLabel);
		
		txtdatewise = new JTextField();
		txtdatewise.setBackground(Color.LIGHT_GRAY);
		txtdatewise.setForeground(new Color(0, 0, 0));
		txtdatewise.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtdatewise.setBounds(294, 135, 280, 29);
		contentPane.add(txtdatewise);
		txtdatewise.setColumns(10);
		
		JButton btnsearch = new JButton("Search");
		btnsearch.setBackground(new Color(221, 221, 221));
		btnsearch.setFont(new Font("Tahoma", Font.PLAIN, 22));
		btnsearch.setBounds(437, 207, 115, 36);
		btnsearch.addActionListener(this);
		contentPane.add(btnsearch);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		String text=e.getActionCommand();
		String appointmentdate=txtdatewise.getText();
		String sql="select  appointmentno, doctorid, patientname, age, problem, appointmentmode, patientvisit from patient_appointment where appointmentdate=?";
		if(text.equalsIgnoreCase("Search")) 
		{ 
		Connection con=DbConnection.createConnection();
		PreparedStatement ps=null;
		ResultSet rs=null;
		try {
			ps=con.prepareStatement(sql);
			ps.setString(1, appointmentdate);
			rs=ps.executeQuery();
			
				
				TableModel model=DbUtils.resultSetToTableModel(rs);
				table.setModel(model);
				
			
			
		}catch(SQLException se) {
			se.printStackTrace();
		}
		}

	}
}