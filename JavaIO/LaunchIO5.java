package JavaIO;

import java.io.*;
public class LaunchIO5 
{
	public static void main(String[] args) throws IOException 
	{
		
		String filePath="G:\\STS_ALL_Projects\\CoreJavaTeluskoInSTSIDE\\JavaIO\\src\\JavaFiles\\java.txt";
		FileWriter writer =null;
		BufferedWriter bwriter=null;
		try
		{
			File file1=new File(filePath);
			writer=new FileWriter(file1, true);
			bwriter=new BufferedWriter(writer);
			
			bwriter.write("Alien");
			bwriter.newLine();
			bwriter.write(66);
			bwriter.newLine();
			bwriter.write(97);
			bwriter.newLine();
			char ch[]= {'j', 'a','v','a'};
			bwriter.write(ch);
			bwriter.newLine();
			System.out.println("Open java.txt file in your hd");
			
			
			
		}
		catch(Exception e)
		{
			System.out.println("Some problem");
		}
		finally
		{
			bwriter.flush();
			bwriter.close();
		}
			
	}

}
