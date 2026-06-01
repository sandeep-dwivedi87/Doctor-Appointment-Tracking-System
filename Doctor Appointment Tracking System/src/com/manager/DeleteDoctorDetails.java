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
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.JTextField;
import javax.swing.JButton;

import java.sql.*;
public class DeleteDoctorDetails extends JFrame implements ActionListener, KeyListener{

	private JPanel contentPane;
	private JTextField txtdoctorid;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DeleteDoctorDetails frame = new DeleteDoctorDetails();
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
	public DeleteDoctorDetails() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 565, 321);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Doctor Id:-");
		lblNewLabel.setFont(new Font("Calibri", Font.PLAIN, 20));
		lblNewLabel.setBounds(60, 48, 107, 28);
		contentPane.add(lblNewLabel);
		
		txtdoctorid = new JTextField();
		txtdoctorid.setBackground(Color.LIGHT_GRAY);
		txtdoctorid.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtdoctorid.setBounds(213, 45, 229, 28);
		contentPane.add(txtdoctorid);
		txtdoctorid.setColumns(10);
		
		JButton btndelete = new JButton("Delete");
		btndelete.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btndelete.setBounds(322, 137, 120, 28);
		btndelete.addActionListener(this);
		btndelete.addKeyListener(this);
		contentPane.add(btndelete);
	}

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		int keycode=e.getKeyCode();
		if(keycode==10)
			deleteDoctor();

	}

	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		deleteDoctor();
	}
		public void deleteDoctor() {
		String doctorid=txtdoctorid.getText().trim();
		if(doctorid.isEmpty()) 
		{
			JOptionPane.showMessageDialog(this, "Please Fill Data", "Required Feild", JOptionPane.ERROR_MESSAGE);
		}
		else
		{
			int choice=JOptionPane.showConfirmDialog(this, "Are you sure to delete "+doctorid+" Doctor");
			System.out.println(choice);
			
			if(choice==0)
			{
			String delete_query="delete from doctor_details where doctor_id=?";
			Connection con=DbConnection.createConnection();
			PreparedStatement ps=null;
			try {
				ps=con.prepareStatement(delete_query); 				
				ps.setString(1, doctorid);
				System.out.println(ps);
				
				int status=ps.executeUpdate();
				
				
				if(status>0)
				{
					JOptionPane.showMessageDialog(this, doctorid+" Details are deleted successfully");
				}
				else {
					JOptionPane.showMessageDialog(this, doctorid+" invalid id ");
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
			
			} //if close
		}
	
	}

}