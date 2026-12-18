package User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import User.*;

public class UserOption extends JFrame{
	
	private ImageIcon obj,obj_1,obj_2,obj_3,obj_4;
	private Container c;
	private JLabel level, level_1, level_2, level_3, level_4;
	private JButton JBut_1,JBut_2,JBut_3;
	private Cursor sample;
	private Font f;
	//private Car_Demo_1 done;
	
	public UserOption(){
		
		demo();
		
		
		
		this.setVisible(true);
	    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	 
	    this.setBounds(10,10,1280,720);
	    this.setTitle("Demo");

        this.setResizable(false);
		
		
		
		
		
		
		
	}
	
	
	
	
	
	void demo(){
		
		obj = new ImageIcon("images/cafe-logo.jpg");
		
		obj_1 = new ImageIcon("images/display-cafe.jpg");
		
		obj_2 = new ImageIcon("images/food-icon.jpg");
		
		obj_3 = new ImageIcon("images/Reserved.jpg");
		
		obj_4 = new ImageIcon("images/cafe-face.jpg");
		
		
		
		
		
	 
	    this.setIconImage(obj.getImage());
		
        c = new Container();
		
		c = this.getContentPane();
		//c.setBackground(Color.RED);
		
		c.setLayout(null);
		
		
		f = new Font("Times New Roman",Font.BOLD + Font.ITALIC,18);
		
		
		
		
	
		JBut_1 = new JButton(obj_2);
		JBut_2 = new JButton(obj_4);
		JBut_3 = new JButton(obj_3);
		
		
		
		
		
		sample = new Cursor(Cursor.HAND_CURSOR);
		
		
		
		
		
		 
		JBut_1.setBounds(340,300,100,100);
		JBut_1.setCursor(sample); 
		
		
		
		JBut_2.setBounds(540,300,100,100);
		JBut_2.setCursor(sample);
		
		
		
		JBut_3.setBounds(740,300,100,100);
		JBut_3.setCursor(sample);
		
		
		
		
		
	
		c.add(JBut_1);
		c.add(JBut_2);
		c.add(JBut_3);
		
		
		
		
		
		level = new JLabel();
		
		level_1 = new JLabel(obj_1);
		
		level_1.setBounds(0,0,obj_1.getIconWidth(),obj_1.getIconHeight());
		
		level_2 = new JLabel();
		
		level_3 = new JLabel();
		
		level_4 = new JLabel();
		
		
		
		
		
		level.setText("WELCOME TO AIUB CAFE SHOP:");
		
        level.setBounds(10,10,325,40);
		
		level.setFont(f);
		
		level.setForeground(Color.WHITE);
		
		
		
		
		
		
		
		
		level_2.setText("FOOD");
		
        level_2.setBounds(355,410,60,30);
		
		level_2.setFont(f);
		
		level_2.setForeground(Color.WHITE);
		
		
		
		level_3.setText("VISIT");
		
        level_3.setBounds(555,410,60,30);
		
		level_3.setFont(f);
		
		level_3.setForeground(Color.WHITE);
		
		
		
		
		
		
		
		level_4.setText("RESERVATION");
		
        level_4.setBounds(735,410,140,30);
		
		level_4.setFont(f);
		
		level_4.setForeground(Color.WHITE);
		
		
		
		
		JBut_1.addActionListener(new ActionListener(){
			
			public void actionPerformed(ActionEvent e)
			{
				if(e.getSource()==JBut_1)
				{
					dispose();
					
					new Menu();
					
				}
				
			}
			
		});
		
		
		
		
		
		
		JBut_2.addActionListener(new ActionListener(){
			
			public void actionPerformed(ActionEvent e)
			{
				if(e.getSource()==JBut_2)
				{
					dispose();
					
					new UserView();
					
				}
				
			}
			
		});
		
		
		
		JBut_3.addActionListener(new ActionListener(){
			
			public void actionPerformed(ActionEvent e)
			{
				if(e.getSource()==JBut_3)
				{
					dispose();
					
					new Rev();
					
				}
				
			}
			
		});
		
		
		
		
		
		c.add(level);
		
		c.add(level_2);
		
		c.add(level_3);
		
		c.add(level_4);
		
		c.add(level_1);
		
		
	}
/*
public static void main(String[] args){

     UserOption ob = new UserOption();
	 
	 ob.setVisible(true);
	 ob.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	 
	 ob.setBounds(10,10,1280,720);
	 ob.setTitle("Demo");

     ob.setResizable(false);
	 
	 

}
*/
}