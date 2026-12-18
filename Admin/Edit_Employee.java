package Admin;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import Admin.*;

public class Edit_Employee extends JFrame implements ActionListener{
	
	private ImageIcon obj,obj_1;
	private Container c;
	private JLabel level;
	private JButton JBut,JBut_1,JBut_2,JBut_3,JBut_4,JBut_5;
	private JLabel level_1,level_2,level_3,level_4,level_5,level_6;
	private Cursor sample;
	private Font f,f_1;
	
	private JTable JTab;
	
	private DefaultTableModel DTab;
	
	private JScrollPane scroll;
	
	
	
	private String[] col_opt = {"NAME","NUM","EM-ID","SALARY","ADDRESS"};
	
	private String[] row_opt = new String[5];
	
	private JTextField JText_2,JText_3,JText_4,JText_5,JText_6;
	
	
	
	public Edit_Employee(){
		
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
		
		
	    this.setIconImage(obj.getImage());
		
        c = new Container();
		
		c = this.getContentPane();
		//c.setBackground(Color.RED);
		
		c.setLayout(null);
		
		
		f = new Font("Times New Roman",Font.BOLD + Font.ITALIC,18);
		
		f_1 = new Font("Times New Roman",Font.BOLD + Font.ITALIC,26);
		
		
		
		
		sample = new Cursor(Cursor.HAND_CURSOR);
		
		
		
		
		
		ImageIcon fprev = new ImageIcon("images/in previous.png");
		
		JBut = new JButton();
		
		JBut_1 = new JButton();
		
		JBut_2 = new JButton();
		
		JBut_3 = new JButton();
		
		JBut_5 = new JButton(fprev);
		
		
		
		
		
		
		JBut.setText("ADD");
		
        JBut.setBounds(30,430,150,40);
		
		JBut.setFont(f);
		
		JBut.setForeground(Color.BLUE);
		
		JBut.setBackground(Color.WHITE);
	     
		JBut.setCursor(sample); 
		
		
		
		
		JBut_1.setText("DELETE");
		
        JBut_1.setBounds(270,430,150,40);
		
		JBut_1.setFont(f);
		
		JBut_1.setForeground(Color.BLUE);
		
		JBut_1.setBackground(Color.WHITE);
	     
		JBut_1.setCursor(sample); 
		
		
		
		JBut_2.setText("UPDATE");
		
        JBut_2.setBounds(30,490,150,40);
		
		JBut_2.setFont(f);
		
		JBut_2.setForeground(Color.BLUE);
		
		JBut_2.setBackground(Color.WHITE);
	     
		JBut_2.setCursor(sample); 
		
		
		
		JBut_3.setText("CLEAR");
		
        JBut_3.setBounds(270,490,150,40);
		
		JBut_3.setFont(f);
		
		JBut_3.setForeground(Color.BLUE);
		
		JBut_3.setBackground(Color.WHITE);
	     
		JBut_3.setCursor(sample); 
		
		
		
		
		JBut_5.setToolTipText("PREVIOUS");
		
        JBut_5.setBounds(30,630,100,40);
		
		JBut_5.setFont(f);
		
		JBut_5.setOpaque(false);
		
		JBut_5.setBackground(Color.BLACK);
	     
		JBut_5.setCursor(sample); 
		
	    JBut_5.setBorder(BorderFactory.createEmptyBorder());
		
        JBut_5.setVisible(true);
		
		
		
		
		
		
		
		
		
		
		
		c.add(JBut);
		c.add(JBut_1);
		c.add(JBut_2);
		c.add(JBut_3);
		c.add(JBut_5);
		
		
		
		level = new JLabel();
		
		level_2 = new JLabel();
		
		level_3 = new JLabel();
		
		level_4 = new JLabel();
		
		level_5 = new JLabel();
		
		level_6 = new JLabel();
		
		
		
		level_1 = new JLabel(obj_1);
		
		level_1.setBounds(0,0,obj_1.getIconWidth(),obj_1.getIconHeight());
		
		
		
		
		
		level.setText("EMPLOYEE'S INFORMATION:");
		
        level.setBounds(300,10,400,40);
		
		level.setFont(f_1);
		
		level.setForeground(Color.WHITE);
		
		level.setOpaque(true);
		
		level.setBackground(Color.BLUE);
		
		
		
		
		level_2.setText("FIRST NAME:");
		
        level_2.setBounds(10,65,150,40);
		
		level_2.setFont(f);
		
		level_2.setForeground(Color.WHITE);
		
		level_2.setOpaque(true);
		
		level_2.setBackground(Color.BLUE);
		
		
		
		
	    JText_2 = new JTextField();
	
		JText_2.setBounds(240,65,200,40);
		
		JText_2.setFont(f);
		
		JText_2.setForeground(Color.BLACK);
		
		JText_2.setBackground(Color.WHITE);
		
		
		
		
		
		
		
		
		level_3.setText("PHONE NUM::");
		
        level_3.setBounds(10,135,150,40);
		
		level_3.setFont(f);
		
		level_3.setForeground(Color.WHITE);
		
		level_3.setOpaque(true);
		
		level_3.setBackground(Color.BLUE);
		
		
		
		JText_3 = new JTextField();
	
		JText_3.setBounds(240,135,200,40);
		
		JText_3.setFont(f);
		
		JText_3.setForeground(Color.BLACK);
		
		JText_3.setBackground(Color.WHITE);
		
		
		
		
		
		
		
		
		level_4.setText("EMPLOYEE ID:");
		
        level_4.setBounds(10,205,150,40);
		
		level_4.setFont(f);
		
		level_4.setForeground(Color.WHITE);
		
		level_4.setOpaque(true);
		
		level_4.setBackground(Color.BLUE);
		
		
		
		JText_4 = new JTextField();
	
		JText_4.setBounds(240,205,200,40);
		
		JText_4.setFont(f);
		
		JText_4.setForeground(Color.BLACK);
		
		JText_4.setBackground(Color.WHITE);
		
		
		
		
		
		level_5.setText("SALARY:");
		
        level_5.setBounds(10,275,150,40);
		
		level_5.setFont(f);
		
		level_5.setForeground(Color.WHITE);
		
		level_5.setOpaque(true);
		
		level_5.setBackground(Color.BLUE);
		
		
		
		JText_5 = new JTextField();
	
		JText_5.setBounds(240,275,200,40);
		
		JText_5.setFont(f);
		
		JText_5.setForeground(Color.BLACK);
		
		JText_5.setBackground(Color.WHITE);
		
	
		
		
		
		
		
		level_6.setText("ADDRESS:");
		
        level_6.setBounds(10,335,150,40);
		
		level_6.setFont(f);
		
		level_6.setForeground(Color.WHITE);
		
		level_6.setOpaque(true);
		
		level_6.setBackground(Color.BLUE);
		
		
		
		JText_6 = new JTextField();
	
		JText_6.setBounds(240,335,200,40);
		
		JText_6.setFont(f);
		
		JText_6.setForeground(Color.BLACK);
		
		JText_6.setBackground(Color.WHITE);
		
		
		
		
		
		
		
		
		
		c.add(level);
		
		c.add(level_2);
		c.add(JText_2);
		
		
		c.add(level_3);
		c.add(JText_3);
		
		
		
		c.add(level_4);
		c.add(JText_4);
		
		
		
		c.add(level_5);
		c.add(JText_5);
		
		
		
		c.add(level_6);
		c.add(JText_6);
		
		
		
		
		
		
		JTab = new JTable();
		
		DTab = new DefaultTableModel();
		
		DTab.setColumnIdentifiers(col_opt);
		
		JTab.setModel(DTab);
		
		JTab.setFont(f);
		
		JTab.setSelectionBackground(Color.PINK);
		
		JTab.setBackground(Color.BLUE);
		
		JTab.setRowHeight(30);
		
		
		
		scroll = new JScrollPane(JTab);
		
		scroll.setBounds(500,65,760,570);
		
		c.add(scroll);
		
		
		
		
		c.add(level_1);
		
		
		
		JBut.addActionListener(this);    
		
		JBut_3.addActionListener(this); 

		JBut_2.addActionListener(this);
		
		JBut_1.addActionListener(this);
		
		JBut_5.addActionListener(this); 
		
		
		
		
		JTab.addMouseListener(new MouseAdapter(){
			
			
			public void mouseClicked(MouseEvent me){
				
				int c = JTab.getSelectedRow();
				
				String na = DTab.getValueAt(c, 0).toString();
				String nu = DTab.getValueAt(c, 1).toString();
				String id = DTab.getValueAt(c, 2).toString();
				String sal = DTab.getValueAt(c, 3).toString();
				String addr = DTab.getValueAt(c, 4).toString();
				
				
				    JText_2.setText(na);
					JText_3.setText(nu);
					JText_4.setText(id);
					JText_5.setText(sal);
					JText_6.setText(addr);
				
			}
			
			
		});
		
		
	}
	
	
	
		public void actionPerformed(ActionEvent e)
			{
				if(e.getSource()==JBut)
				{
					
					row_opt[0] = JText_2.getText();
					row_opt[1] = JText_3.getText();
					row_opt[2] = JText_4.getText();
					row_opt[3] = JText_5.getText();
					row_opt[4] = JText_6.getText();
					
					
					if(row_opt[0].isEmpty() && row_opt[1].isEmpty() && row_opt[2].isEmpty() && row_opt[3].isEmpty() && row_opt[4].isEmpty())
					{
						JOptionPane.showMessageDialog(null, "INVALID ACTIVITY", "INFO",JOptionPane.INFORMATION_MESSAGE);
   
				    
					}
					
					else{
						
					DTab.addRow(row_opt);
					
					}
					
				}
				
				
				else if(e.getSource()==JBut_3)
			    {
					
					JText_2.setText("");
					JText_3.setText("");
					JText_4.setText("");
					JText_5.setText("");
					JText_6.setText("");
					
				}
				
				
				else if(e.getSource()==JBut_1)
			    {
					
					int x = JTab.getSelectedRow();
					
					if(x>=0)
				    {
						DTab.removeRow(x);
						
				    }
					
					else
				    {
						JOptionPane.showMessageDialog(null, "INVALID ACTIVITY", "INFO",JOptionPane.INFORMATION_MESSAGE);
   
				    
					}
					
				
					
					
				}
				
				
				
				
				
				else if(e.getSource()==JBut_2)
			    {
					
					
					int v = JTab.getSelectedRow();
					
					
					String j = JText_2.getText();
					String p = JText_3.getText();
					String h = JText_4.getText();
					String n = JText_5.getText();
					String m = JText_6.getText();
					
					
					
					if(j.isEmpty() && p.isEmpty() && h.isEmpty() && n.isEmpty() && m.isEmpty())
					{
						JOptionPane.showMessageDialog(null, "INVALID ACTIVITY", "INFO",JOptionPane.INFORMATION_MESSAGE);
   
				    
					}
					
					else{
					
					
					
					DTab.setValueAt(j, v, 0);
					DTab.setValueAt(p, v, 1);
					DTab.setValueAt(h, v, 2);
					DTab.setValueAt(n, v, 3);
					DTab.setValueAt(m, v, 4);
					
					
					
					JText_2.setText("");
					JText_3.setText("");
					JText_4.setText("");
					JText_5.setText("");
					JText_6.setText("");
					
					
					}
					
				}

				else if(e.getSource()==JBut_5)
				{
					
					
					dispose();
					
					new AdminOption();
					
				}

				
				
			}
			
			
	
/*

public static void main(String[] args){

     Edit_Employee ob = new Edit_Employee();
	 
	 ob.setVisible(true);
	 ob.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	 
	 ob.setBounds(10,10,1280,720);
	 ob.setTitle("Demo");

     ob.setResizable(false);
	 
	 

}
*/
}