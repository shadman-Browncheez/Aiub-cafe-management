package User;
import java.io.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import User.*;
public class Cancel extends Avail {
	String table;
	String dateTime;

    public Cancel(String table,String dateTime) 
	{
        this.table = table;
        this.dateTime = dateTime;
		
		 if (super.cancelReservation(table,dateTime)) 
		{
           JOptionPane.showMessageDialog(null, "Reservation canceled!");
        } 
		else 
		{
			JOptionPane.showMessageDialog(null, "Only confirmed reservations can be canceled.");
			
        }
    }
}