package com.gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;

public class Welcome extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Welcome frame = new Welcome();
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
	
	public void loadFrame()
	{
		Thread t= new Thread(new Runnable()    // object for the  class which implement runnable interface
		{
			public void run()
			{
				try 
				{
					Thread.sleep(6000);
					Login login=new Login();
					login.setVisible(true);
					
					Welcome.this.dispose();
					
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		});
		
		t.start();    // for  runnable state
	}
	
	
	public Welcome() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 670, 543);
		contentPane = new JPanel();
		contentPane.setBackground(Color.ORANGE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Welcome...");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 98));
		lblNewLabel_1.setBounds(10, 109, 620, 346);
		contentPane.add(lblNewLabel_1);
		
		loadFrame();
	}
}