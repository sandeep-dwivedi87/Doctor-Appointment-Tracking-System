package com.officeexecutive;

import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.gui.Doctor_Details;
import com.gui.DateWiseAppointment;
import com.gui.DoctorIdWiseAppointment;
import com.gui.Login;
import com.manager.AddDoctorDetails;

import java.awt.Color;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

import javax.swing.JLabel;
import javax.swing.ImageIcon;

public class Executiveloginpage extends JFrame implements ActionListener , WindowListener{

	private JPanel contentPane;
	private JPanel contentPane_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Executiveloginpage frame = new Executiveloginpage();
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
	public Executiveloginpage() {
		
		this.addWindowListener(this);
		
		setExtendedState(Frame.MAXIMIZED_BOTH);
		setTitle("Receptionist Management");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 724, 478);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(213, 255, 234));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		
		JMenuBar menuBar = new JMenuBar();
		menuBar.setBackground(new Color(255, 130, 130));
		setJMenuBar(menuBar);

		JMenu mnpatient = new JMenu("Patient");
		mnpatient.setFont(new Font("Tahoma", Font.PLAIN, 16));
		menuBar.add(mnpatient);
		
		JMenuItem mi_addpatient = new JMenuItem("Add Patient");
		mi_addpatient.setBackground(new Color(255, 206, 255));
		mi_addpatient.setForeground(new Color(0, 0, 0));
		mi_addpatient.setFont(new Font("Tahoma", Font.PLAIN, 14));
		mnpatient.add(mi_addpatient);
		mi_addpatient.addActionListener(this);
		
		JMenuItem mi_updatepatient = new JMenuItem("Update Patient");
		mi_updatepatient.setBackground(new Color(255, 206, 255));
		mi_updatepatient.setForeground(new Color(0, 0, 0));
		mi_updatepatient.setFont(new Font("Tahoma", Font.PLAIN, 14));
		mnpatient.add(mi_updatepatient);
		mi_updatepatient.addActionListener(this);
		
		JMenuItem mi_search = new JMenuItem("Search Patient");
		mi_search.setFont(new Font("Tahoma", Font.PLAIN, 14));
		mi_search.setBackground(new Color(255, 206, 255));
		mnpatient.add(mi_search);
		mi_search.addActionListener(this);
		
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
		
		contentPane_1 = new JPanel();
		contentPane_1.setBackground(Color.ORANGE);
		contentPane_1.setBorder(new EmptyBorder(5, 5, 5, 5));

		
		setContentPane(contentPane_1);
		contentPane_1.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Welcome in Executive Dashboard...");
		lblNewLabel.setFont(new Font("Calibri", Font.BOLD, 40));
		lblNewLabel.setBounds(10, 88, 656, 104);
		contentPane_1.add(lblNewLabel);
		
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		String menu_text=e.getActionCommand();
		if(menu_text.equalsIgnoreCase("Add Patient"))
		{
			Patient_Appointment pa=new Patient_Appointment();
			pa.setVisible(true);
		}
		
		if(menu_text.equalsIgnoreCase("Update Patient"))
		{
			UpdatePatientDetails up=new UpdatePatientDetails();
			up.setVisible(true);
		}
		
		if(menu_text.equalsIgnoreCase("Search Patient"))
		{
			SearchPatientDetails sp=new SearchPatientDetails();
			sp.setVisible(true);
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
			DateWiseAppointment ad=new DateWiseAppointment();
			ad.setVisible(true);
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