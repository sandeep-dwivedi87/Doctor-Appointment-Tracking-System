package com.gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.awt.Color;
import javax.swing.border.LineBorder;

import com.manager.Managerlogin;
import com.officeexecutive.Executiveloginpage;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JPasswordField;
import java.awt.Toolkit;
import javax.swing.ImageIcon;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;

import java.awt.event.*;
import java.awt.Frame;
import java.awt.SystemColor;

public class Login extends JFrame implements ActionListener {

	private JPanel contentPane;
	private JTextField txtuserid;
	private JPasswordField txtuserpass;
	
	private JRadioButton rdmanager,rdreceptionist;
	
	private final ButtonGroup btnrole = new ButtonGroup();
	private JLabel lblNewLabel_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Login frame = new Login();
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
	public Login() {
		
		setForeground(new Color(0, 0, 0));
		setFont(new Font("Tahoma", Font.PLAIN, 22));
		setTitle("Login");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 660, 417);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new LineBorder(new Color(0, 0, 0)));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblUserId = new JLabel("User Id:-");
		lblUserId.setFont(new Font("Calibri", Font.PLAIN, 20));
		lblUserId.setBounds(91, 46, 89, 32);
		contentPane.add(lblUserId);
		
		txtuserid = new JTextField();
		txtuserid.setBackground(SystemColor.activeCaption);
		txtuserid.setFont(new Font("Lucida Console", Font.PLAIN, 16));
		txtuserid.setBounds(254, 47, 263, 28);
		contentPane.add(txtuserid);
		txtuserid.setColumns(10);
		
		JLabel lblPassword = new JLabel("Password:-");
		lblPassword.setFont(new Font("Calibri", Font.PLAIN, 20));
		lblPassword.setBounds(91, 108, 109, 32);
		contentPane.add(lblPassword);
		
		JButton btnsubmit = new JButton("Submit");
		btnsubmit.setBackground(new Color(255, 153, 153));
		btnsubmit.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnsubmit.setBounds(268, 269, 148, 42);
		contentPane.add(btnsubmit);
		
		btnsubmit.addActionListener(this);
		
		txtuserpass = new JPasswordField();
		txtuserpass.setBackground(SystemColor.activeCaption);
		txtuserpass.setBounds(254, 113, 263, 32);
		contentPane.add(txtuserpass);
		
		 rdmanager = new JRadioButton("Manager");
		 rdmanager.setBackground(SystemColor.activeCaption);
		btnrole.add(rdmanager);
		rdmanager.setFont(new Font("Tahoma", Font.BOLD, 16));
		rdmanager.setBounds(254, 188, 109, 32);
		contentPane.add(rdmanager);
		
		 rdreceptionist = new JRadioButton("Executive");
		 rdreceptionist.setBackground(SystemColor.activeCaption);
		btnrole.add(rdreceptionist);
		rdreceptionist.setFont(new Font("Tahoma", Font.BOLD, 16));
		rdreceptionist.setBounds(390, 188, 130, 33);
		contentPane.add(rdreceptionist);
		
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		String id=txtuserid.getText().trim();
		
		char []pws=txtuserpass.getPassword();
		String pass=String.valueOf(pws);
		
		String role="";
		
		if(rdmanager.isSelected())
		{
			role=rdmanager.getText();
		}
		
		if(rdreceptionist.isSelected())
		{
			role=rdreceptionist.getText();
		}
		
		if(id.isEmpty() || pass.isEmpty() || role.isEmpty())
		{
			JOptionPane.showMessageDialog(this, "Please Enter Data/select data", "Mandatory Field Info", JOptionPane.ERROR_MESSAGE);
		}
		else {
			
			if(id.equalsIgnoreCase("Sandeep") && pass.equals("210301") && role.equals("Manager"))
			{
				Managerlogin admin=new Managerlogin();
				admin.setVisible(true);
				this.dispose(); // for delete the object of frame
			}
			else if(id.equalsIgnoreCase("Kuldeep") && pass.equals("Lucknow") && role.equals("Executive"))
			{
				Executiveloginpage clerk=new Executiveloginpage();
				clerk.setVisible(true);
				this.dispose();
			}
			else {
				JOptionPane.showMessageDialog(this, "Invalid login", "Mandatory fill all Information", JOptionPane.ERROR_MESSAGE);
			}
		}
	}
}



