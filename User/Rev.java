package User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import User.*; 

public class Rev implements ActionListener
{
	JFrame frame;
	JButton button1,button2,button3;
	JLabel label1,label2,label3,label4,label5,label6;
	JTextField textField1,textField2,textField3,textField4;
	ImageIcon image;
	String x;
	String y;
	
	
	public Rev()
	{
		frame=new JFrame();
		
		button1=new JButton();
		button2=new JButton();
		button3=new JButton();
		
		label1=new JLabel();
		label2=new JLabel();
		label3=new JLabel("Name:");
		label4=new JLabel("Table no:");
		label5=new JLabel("Time");
		label6=new JLabel("Date:");
		
		textField1=new JTextField();
		textField2=new JTextField();
		textField3=new JTextField();
		textField4=new JTextField();
		
		image=new ImageIcon("images/table.png");
		
		label1.setIcon(image);
		label1.setBounds(0,0,1280,720);
		
		
		label2.setForeground(Color.YELLOW);
		label2.setBounds(300,0,1000,130);
		label2.setText("Welcome To Our Cafe");
		label2.setFont(new Font("CONSOLAS",Font.BOLD,60));
		
		label3.setForeground(Color.WHITE);
		label3.setBounds(400,120,100,50);
		label3.setFont(new Font("CONSOLAS",Font.BOLD,25));
		
		label4.setForeground(Color.WHITE);
		label4.setBounds(345,180,150,50);
		label4.setFont(new Font("CONSOLAS",Font.BOLD,25));
		
		label5.setForeground(Color.WHITE);
		label5.setBounds(400,240,100,50);
		label5.setFont(new Font("CONSOLAS",Font.BOLD,25));
		
		label6.setForeground(Color.WHITE);
		label6.setBounds(400,300,100,50);
		label6.setFont(new Font("CONSOLAS",Font.BOLD,25));
		
		textField1.setBounds(470,130,200,25);
		textField1.setFont(new Font("Consolas",Font.PLAIN,20));
		
		textField2.setBounds(470,190,200,25);
		textField2.setFont(new Font("Consolas",Font.PLAIN,20));
		
		textField3.setBounds(470,250,200,25);
		textField3.setFont(new Font("Consolas",Font.PLAIN,20));
		
		textField4.setBounds(470,310,200,25);
		textField4.setFont(new Font("Consolas",Font.PLAIN,20));
		
		
		
		button1.setText("Cancel");
		button1.setFont(new Font("CONSOLAS",Font.BOLD,18));
		button1.addActionListener(this);
		button1.setFocusable(false);
		button1.setBackground(Color.BLUE);
		button1.setForeground(Color.WHITE);
		button1.setBounds(480,380,100,35);
		
		
		button2.setText("Ok");
		button2.setFont(new Font("CONSOLAS",Font.BOLD,25));
		button2.addActionListener(this);
		button2.setFocusable(false);
		button2.setBackground(Color.BLUE);
		button2.setForeground(Color.WHITE);
		button2.setBounds(660,380,100,35);
		
		button3.setText("Back");
		button3.setFont(new Font("CONSOLAS",Font.BOLD,25));
		button3.addActionListener(this);
		button3.setFocusable(false);
		button3.setBackground(Color.BLUE);
		button3.setForeground(Color.WHITE);
		button3.setBounds(300,380,100,35);
		
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setBounds(150,50,1280,720);
		frame.setLayout(null);
		frame.setResizable(false);
		frame.getContentPane().setBackground(Color.LIGHT_GRAY);
		frame.setTitle("CAFE");
		
		
		label1.add(button1);
		label1.add(button2);
		label1.add(button3);
		
		label1.add(label2);
		label1.add(label3);
		label1.add(label4);
		label1.add(label5);
		label1.add(label6);
		
		label1.add(textField1);
		label1.add(textField2);
		label1.add(textField3);
		label1.add(textField4);
		
		frame.add(label1);
		
		
		frame.setVisible(true);
	}
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource()==button2)
		{
			if(textField1.getText().isEmpty()||textField2.getText().isEmpty()||textField3.getText().isEmpty()||textField4.getText().isEmpty())
			{
				JOptionPane.showMessageDialog(null,"Fill up all the field");
			}
			else
			{
				x=textField2.getText();
				y=textField3.getText();
				if(Integer.parseInt(x)>20)
				{
					JOptionPane.showMessageDialog(null,"We have capacity for 20 tables");
				}
				else
				{
					Reservation ob=new Reservation(x,y);
				}
			}
		}
		if(e.getSource()==button1)
		{
			if(textField1.getText().isEmpty()||textField2.getText().isEmpty()||textField3.getText().isEmpty()||textField4.getText().isEmpty())
			{
				JOptionPane.showMessageDialog(null,"Fill up all the field");
			}
			else
			{
				x=textField2.getText();
				y=textField3.getText();
				Cancel ob=new Cancel(x,y);
			}	
		}
		if(e.getSource()==button3)
		{
			frame.dispose();
			new UserOption();
		}
	}
}