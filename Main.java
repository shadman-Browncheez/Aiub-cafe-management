import java.lang.*;
import Admin.*;
import User.*;
import java.util.*;
import javax.swing.JOptionPane;


    public class Main{
	public static void main(String [] args){
		
		int num;
		
		
		         Main ob = new Main();
		         Scanner sc = new Scanner(System.in);
				 
				 
		         System.out.println("\t\t\t\t\t\t\t\t*****************************************************************************************************");
			     System.out.println("\t\t\t\t\t\t\t\t*                                               Welcome!                                            *");
				 System.out.println("\t\t\t\t\t\t\t\t*                                              AIUB CAFE                                            *");
			     System.out.println("\t\t\t\t\t\t\t\t*                                        Best Food In The World!                                    *");
			     System.out.println("\t\t\t\t\t\t\t\t*****************************************************************************************************");
			     System.out.println("\t\t\t\t\t\t\t\t                                                                                                     ");
			     System.out.println("\t\t\t\t\t\t\t\t                                   ______________________________                                    ");
			     System.out.println("\t\t\t\t\t\t\t\t                                  |                              |                                   ");
			     System.out.println("\t\t\t\t\t\t\t\t                                  |         1. Admin             |                                   ");
			     System.out.println("\t\t\t\t\t\t\t\t                                  |         2. User              |                                   ");
			     System.out.println("\t\t\t\t\t\t\t\t                                  |______________________________|                                   ");
			     System.out.println("\t\t\t\t\t\t\t\t                                                                                                     ");
			     System.out.println("\t\t\t\t\t\t\t\t                                                                                                     ");
			     System.out.println("\t\t\t\t\t\t\t\t                                                                                                     ");
			     System.out.println("\t\t\t\t\t\t\t\t   ________________________________                                  ____________________________    ");
			     System.out.println("\t\t\t\t\t\t\t\t  | Project tile : Cafe Management |                                |                          |   ");
			     System.out.println("\t\t\t\t\t\t\t\t  |                                ");
			     System.out.println("\t\t\t\t\t\t\t\t  | Team name    :         |                                        |                            |    ");
			     System.out.println("\t\t\t\t\t\t\t\t  |                                |                                |                            |   ");
			     System.out.println("\t\t\t\t\t\t\t\t  | Group number :               |                                  |                            |   ");
			     System.out.println("\t\t\t\t\t\t\t\t  |________________________________|                                |____________________________|   ");
			     System.out.println("\t\t\t\t\t\t\t\t                                                                                                     ");
			     System.out.println("\t\t\t\t\t\t\t\t                                                                                                     ");
			     System.out.print  ("\t\t\t\t\t\t\t\t                                       Select an Option : ");num = sc.nextInt(); 
		

            //Admin
		    if(num == 1){
				
				
				new Login_Admin();
				
			}
			
            
            //User		
			else if(num == 2){
				
				
				new HomePage();
				
			}
			
			else{
				
				JOptionPane.showInputDialog(null, "INVALID_ACTIVITY", "Information",JOptionPane.WARNING_MESSAGE);
   
				
			}
		
	
	}
}	
	
	
	
			