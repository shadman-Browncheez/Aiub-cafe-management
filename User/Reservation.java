package User;
import java.io.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import User.*; 

public class Reservation extends Check {
	String table;
	String dateTime;

    public Reservation(String table,String dateTime) 
	{
        this.table = table;
        this.dateTime = dateTime;
		
		 if (super.makeReservation(table,dateTime)) 
		{
           JOptionPane.showMessageDialog(null, "Table is not available at the selected date and time.");	
        } 
		else 
		{
			JOptionPane.showMessageDialog(null, "Reservation confirmed!");
			try 
			{
				FileWriter fwrite = new FileWriter(".\\files\\Reserve.txt", true);
				fwrite.write(table+dateTime + "\n");
				fwrite.close();
			} 
			catch (IOException e) 
			{
				System.out.println("Unexpected error occurred");
				e.printStackTrace();
			}
        }
    }
}