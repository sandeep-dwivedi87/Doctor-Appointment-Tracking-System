package com.manager;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.gui.Doctor_Details;
import com.gui.DateWiseAppointment;
import com.gui.DoctorIdWiseAppointment;
import com.gui.Login;

import javax.swing.JMenuBar;
import javax.swing.JMenu;
import java.awt.Font;
import javax.swing.JMenuItem;
import java.awt.Color;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import javax.swing.JLabel;

public class Managerlogin extends JFrame implements ActionListener , WindowListener {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Managerlogin frame = new Managerlogin();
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
	public Managerlogin() {
		
		this.addWindowListener(this);
		
		setExtendedState(Frame.MAXIMIZED_BOTH);
		setTitle("Manager Management");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 750, 570);
		
		JMenuBar menuBar = new JMenuBar();
		menuBar.setBackground(new Color(255, 130, 130));
		setJMenuBar(menuBar);
		
		JMenu mndoctor = new JMenu("Doctor");
		mndoctor.setFont(new Font("Tahoma", Font.PLAIN, 16));
		menuBar.add(mndoctor);
		
		JMenuItem mi_adddoctor = new JMenuItem("Add Doctor");
		mi_adddoctor.setBackground(new Color(255, 206, 255));
		mi_adddoctor.setForeground(new Color(0, 0, 0));
		mi_adddoctor.setFont(new Font("Tahoma", Font.PLAIN, 14));
		mndoctor.add(mi_adddoctor);
		mi_adddoctor.addActionListener(this);
		
		JMenuItem mi_updatedoctor = new JMenuItem("Update Doctor");
		mi_updatedoctor.setBackground(new Color(255, 206, 255));
		mi_updatedoctor.setForeground(new Color(0, 0, 0));
		mi_updatedoctor.setFont(new Font("Tahoma", Font.PLAIN, 14));
		mndoctor.add(mi_updatedoctor);
		mi_updatedoctor.addActionListener(this);
		
		JMenuItem mi_deletedoctor = new JMenuItem("Delete Doctor");
		mi_deletedoctor.setFont(new Font("Tahoma", Font.PLAIN, 14));
		mi_deletedoctor.setBackground(new Color(255, 206, 255));
		mndoctor.add(mi_deletedoctor);
		mi_deletedoctor.addActionListener(this);
		
		JMenu mnreports = new JMenu("Reports");
		mnreports.setFont(new Font("Tahoma", Font.PLAIN, 16));
		menuBar.add(mnreports);
		
		JMenuItem mi_alldoctors = new JMenuItem("All Doctors");
		mi_alldoctors.setBackground(new Color(255, 206, 255));
		mi_alldoctors.setFont(new Font("Tahoma", Font.PLAIN, 14));
		mnreports.add(mi_alldoctors);
		mi_alldoctors.addActionListener(this);
		
		JMenuItem mi_idwiseappointment = new JMenuItem("Id Wise Appointments");
		mi_idwiseappointment.setFont(new Font("Tahoma", Font.PLAIN, 14));
		mi_idwiseappointment.setBackground(new Color(255, 206, 255));
		mnreports.add(mi_idwiseappointment);
		mi_idwiseappointment.addActionListener(this);
		
		JMenuItem mi_datewiseappointment = new JMenuItem("Date Wise Appointments");
		mi_datewiseappointment.setFont(new Font("Tahoma", Font.PLAIN, 14));
		mi_datewiseappointment.setBackground(new Color(255, 206, 255));
		mnreports.add(mi_datewiseappointment);
		mi_datewiseappointment.addActionListener(this);
		
		contentPane = new JPanel();
		contentPane.setBackground(Color.ORANGE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Welcome Manager Deshbord...");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 43));
		lblNewLabel_1.setBounds(10, 171, 692, 137);
		contentPane.add(lblNewLabel_1);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		String menu_text=e.getActionCommand();
		if(menu_text.equalsIgnoreCase("Add Doctor"))
		{
			AddDoctorDetails ad=new AddDoctorDetails();
			ad.setVisible(true);
		}
		if(menu_text.equalsIgnoreCase("Update Doctor"))
		{
			UpdateDoctorDetails ad=new UpdateDoctorDetails();
			ad.setVisible(true);
		}
		if(menu_text.equalsIgnoreCase("Delete Doctor"))
		{
			DeleteDoctorDetails ad=new DeleteDoctorDetails();
			ad.setVisible(true);
		}
		
		if(menu_text.equalsIgnoreCase("All Doctors"))
		{
			Doctor_Details ad=new Doctor_Details();
			ad.setVisible(true);
		}
		if(menu_text.equalsIgnoreCase("Id Wise Appointments"))
		{
			DoctorIdWiseAppointment ad=new DoctorIdWiseAppointment();
			ad.setVisible(true);
		}
		
		if(menu_text.equalsIgnoreCase("Date Wise Appointments"))
		{
			DateWiseAppointment dw=new DateWiseAppointment();
			dw.setVisible(true);
		}

		

		

	}

	@Override
	public void windowOpened(WindowEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void windowClosing(WindowEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void windowClosed(WindowEvent e) {
		// TODO Auto-generated method stub
		Login login=new Login();
		login.setVisible(true);
		this.dispose();
	}

	@Override
	public void windowIconified(WindowEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void windowDeiconified(WindowEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void windowActivated(WindowEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void windowDeactivated(WindowEvent e) {
		// TODO Auto-generated method stub
		
	}
}