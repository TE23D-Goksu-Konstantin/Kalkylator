import java.util.Scanner;


public class App {
    public static void main(String[] args) throws Exception {
        while(true)
        {

            System.out.println("Meny:");
            String[] räknesätt = {"Addition", "Subtraktion", "Multiplikation", "Division", "Avsluta"};
            
            for(int i = 0; i < räknesätt.length; i++) 
            {
                System.out.println((i+1) + ". " + räknesätt[i]); //ez streamline
            }
            Scanner tb = new Scanner(System.in);
            System.out.print("Ange val: ");
            
            String rs = tb.nextLine();
            int rs2 = Integer.parseInt(rs);
            
            System.out.print("Ange tal: "); 
            String tal1 = tb.nextLine();
            float talOut1 = Float.parseFloat(tal1);
            
            System.out.print("Ange tal: "); 
            String tal2 = tb.nextLine();
            float talOut2 = Float.parseFloat(tal2);
            
            float svar;
            if(rs2 == 1)
            {
                svar = talOut1 + talOut2;
                System.out.println("Svar: " + svar);
            }
            else if(rs2 == 2)
            {
                svar = talOut1 - talOut2;
                System.out.println("Svar: " + svar);
            }
            else if(rs2 == 3)
            {
                svar = talOut1 * talOut2;
                System.out.println("Svar: " + svar);
            }
            else if(rs2 == 4)
            {
                svar = talOut1 / talOut2;
                System.out.println("Svar: " + svar);
            }
            else if(rs2 == 5)
            {
                System.exit(0);
            }
            else
            {
               continue; 
            }
            Thread.sleep(5000);
            
        }
    }
}
    