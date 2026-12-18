package User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.BorderFactory;
import javax.swing.border.Border;
import User.*;


public class HomePage extends JFrame{
	
	private ImageIcon obj,obj_1,obj_2;
	private Container c;
	private JLabel level;
	private JButton JBut;
	private JLabel level_1;
	private Cursor sample;
	private Font f;
	
	
	public HomePage(){
		
		demo();
		
		
		
		this.setVisible(true);
	    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	 
	    this.setBounds(10,10,1200,720);
	    this.setTitle("Demo");

        this.setResizable(false);
		
		
		
		
		
		
		
	}
	
	void demo(){
		
		obj = new ImageIcon("images/cafe-logo.jpg");
		
		obj_1 = new ImageIcon("images/Cafe_Display_GIF.gif");
		
		obj_2 = new ImageIcon("images/in right.png");
	 
	    this.setIconImage(obj.getImage());
		
        c = new Container();
		
		c = this.getContentPane();
		//c.setBackground(Color.RED);
		
		c.setLayout(null);
		
		
		f = new Font("Times New Roman",Font.BOLD + Font.ITALIC,18);
		
		
		
		
		
		JBut = new JButton(obj_2);
		
		sample = new Cursor(Cursor.HAND_CURSOR);
		
		
		
		JBut.setToolTipText("Next");
		
        JBut.setBounds(1110,610,45,45);
		
		JBut.setFont(f);
		
		JBut.setOpaque(false);
		
		JBut.setBackground(Color.BLACK);
	     
		JBut.setCursor(sample); 
		
	    JBut.setBorder(BorderFactory.createEmptyBorder());
		
        JBut.setVisible(true);
		
		c.add(JBut);
		
		
		
		
		level = new JLabel();
		
		level_1 = new JLabel(obj_1);
		
		level_1.setBounds(0,0,obj_1.getIconWidth(),obj_1.getIconHeight());
		
		
		
		level.setText("WELCOME TO AIUB CAFE SHOP:");
		
        level.setBounds(10,10,325,40);
		
		level.setFont(f);
		
		level.setForeground(Color.WHITE);
		
		
		
		JBut.addActionListener(new ActionListener(){
			
			public void actionPerformed(ActionEvent e)
			{
				if(e.getSource()==JBut)
				{
					dispose();
					
					new UserOption();
					
				}
				
			}
			
		});
		
	
		
		
		
		
		
		
		c.add(level);
		
		c.add(level_1);
		
		
		
	}
/*
public static void main(String[] args){

     HomePage ob = new HomePage();
	 
	 ob.setVisible(true);
	 ob.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	 
	 ob.setBounds(10,10,1280,720);
	 ob.setTitle("Demo");

     ob.setResizable(false);
	 
	 

}
*/
}