package JavaIO;


import java.io.*;


public class LaunchIO3 {

	public static void main(String[] args) throws IOException 
	{
		String filePath="G:\\STS_ALL_Projects\\CoreJavaTeluskoInSTSIDE\\JavaIO\\src\\JavaFiles\\java.txt";
		FileWriter writer =null;
		
		try
		{
			File file1=new File(filePath);
			writer =new FileWriter(file1, true);
			
			writer.write("Java");
			writer.write("\n");
			writer.write(65);
			writer.write("\n");
			writer.write(97);
			writer.write("\n");
			char ch[]= {'a', 'l', 'i', 'e', 'n'};
			writer.write(ch);
			writer.write("\n");
			
	
		}
		catch(Exception e)
		{
			System.out.println("Some Problem");
		}
		finally
		{
			writer.close();
		}

	}

}
