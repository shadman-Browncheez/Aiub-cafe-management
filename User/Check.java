package User;

import java.io.File;   
  
import java.io.FileNotFoundException;   
 
import java.util.Scanner;

import User.*; 

public class Check implements InterReservation 
{
	String na;
    public Check() 
	{}
	public boolean makeReservation(String table,String dateTime) 
	{ 
		na=table+dateTime;
        try 
		{  
             
            File f1 = new File(".\\files\\Reserve.txt");    
            Scanner dataReader = new Scanner(f1);  
            while (dataReader.hasNextLine()) 
			{  
                String fileData = dataReader.nextLine();  
                if(fileData.equals(na)) 
				{
					dataReader.close(); 
					return true;
				}
            }  
            dataReader.close();
			return false;
        } 
		catch (FileNotFoundException exception) 
		{  
            System.out.println("Unexcpected error occurred!");  
            exception.printStackTrace();  
			return true;
        }  
    } 
}	

    