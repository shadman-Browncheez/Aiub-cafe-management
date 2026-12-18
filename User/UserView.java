package User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import User.*;


public class UserView extends JFrame{
	
	private ImageIcon obj,obj_1;
	private Container c;
    private JButton JBut,JBut_1;
	private JLabel level_1,level_2;
	private Cursor sample;
	private Font f;
	private JPanel JPan;
	
    private String[] img_name ={"images/view_0.jpg","images/view_2.jpg","images/view_3.jpg","images/view_4.jpg","images/view_5.jpg","images/view_6.jpg","images/view_7.jpg","images/view_8.jpg","images/view_9.jpg"};
		
	
	private ImageIcon icon;
	
	private CardLayout card;

	
	public UserView(){
		
		demo();
		
		
		
		this.setVisible(true);
	    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	 
	    this.setBounds(10,10,1280,720);
	    this.setTitle("Demo");

        this.setResizable(false);
		
		
		
		
		
		showImage();
		
		
	}
	
	
	
	
	
	public void showImage(){
		
		
		
		for(String x: img_name){
			
			icon = new ImageIcon(x);
			
			//resize image.
			
			Image img = icon.getImage();
			
			Image new_img = img.getScaledInstance(JPan.getWidth(),JPan.getHeight(), Image.SCALE_SMOOTH);
			
			icon = new ImageIcon(new_img);
			
			
			level_2 = new JLabel(icon);
			
			JPan.add(level_2);
			
		}
		
		
		
		
	}
	
	
	
	
	
	
	void demo(){
		
		obj = new ImageIcon("images/cafe-logo.jpg");
		
		obj_1 = new ImageIcon("images/display-cafe.jpg");
	 
	    this.setIconImage(obj.getImage());
		
        c = new Container();
		
		c = this.getContentPane();
		//c.setBackground(Color.RED);
		
		c.setLayout(null);
		
		
		f = new Font("Times New Roman",Font.BOLD + Font.ITALIC,18);
		
		
		
		ImageIcon fnext = new ImageIcon("images/in right.png");
		
		ImageIcon fprev = new ImageIcon("images/in previous.png");
		
		
		JBut = new JButton(fnext);
		JBut_1 = new JButton(fprev);
		
		sample = new Cursor(Cursor.HAND_CURSOR);
		
		
		
		JBut.setToolTipText("Next");
		
        JBut.setBounds(1150,630,100,40);
		
		JBut.setFont(f);
		
		JBut.setOpaque(false);
		
		JBut.setBackground(Color.BLACK);
	     
		JBut.setCursor(sample); 
		
	    JBut.setBorder(BorderFactory.createEmptyBorder());
		
        JBut.setVisible(true);
		
		
		
		JBut_1.setToolTipText("PREVIOUS");
		
        JBut_1.setBounds(30,630,100,40);
		
		JBut_1.setFont(f);
		
		JBut_1.setOpaque(false);
		
		JBut_1.setBackground(Color.BLACK);
	     
		JBut_1.setCursor(sample); 
		
	    JBut_1.setBorder(BorderFactory.createEmptyBorder());
		
        JBut_1.setVisible(true);
		
		
		
		c.add(JBut);
		
		c.add(JBut_1);
		
		
		
		
		
		
		level_1 = new JLabel(obj_1);
		
		level_1.setBounds(0,0,obj_1.getIconWidth(),obj_1.getIconHeight());
		
		
		
		
		
		
		
		card = new CardLayout();
		
		
		
		JPan = new JPanel(card);
		
        JPan.setBounds(0,0,1280,720);
		
		c.add(JPan);
		
		
		
		
		
		JBut.addActionListener(new ActionListener(){
			
			public void actionPerformed(ActionEvent e)
			{
				
				if(e.getSource()==JBut)
				{
					
					card.next(JPan);
		
					
				}
				
				
				
			}
			
		});
		
		
		
		JBut_1.addActionListener(new ActionListener(){
			
			public void actionPerformed(ActionEvent e)
			{
				
				if(e.getSource()==JBut_1)
				{
					
					dispose();
					
					new UserOption();
					
					
				}
				
				
			}
			
		});
		
		
		
		
		c.add(level_1);
		
		
		
		
	}
/*
public static void main(String[] args){

     UserView ob = new UserView();
	 
	 ob.setVisible(true);
	 ob.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	 
	 ob.setBounds(10,10,1280,720);
	 ob.setTitle("Demo");

     ob.setResizable(false);
	 
	 

}
*/
}