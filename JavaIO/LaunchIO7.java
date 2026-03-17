package JavaIO;

import java.io.*;
public class LaunchIO7 
{

	public static void main(String[] args) 
	{
		 String filePath="G:\\STS_ALL_Projects\\CoreJavaTeluskoInSTSIDE\\JavaIO\\src\\JavaFiles\\java.txt";
         FileWriter writer=null;
         PrintWriter print=null;
		 
		 try
         {
			 File file1=new File(filePath);
			 writer=new FileWriter(file1);
			 print=new PrintWriter(writer);
			 
			 print.write(65);//A
			 print.write("\n");
			 
			 print.println("JAVA");
			 print.println('A');
			 print.println(true);
			 print.println(44.5);
			 print.println(65);
        	 
         }
         catch(Exception e)
         {
        	 System.out.println("Some problem");
         }
         finally
         {
        	 print.close();
         }
	}

}
