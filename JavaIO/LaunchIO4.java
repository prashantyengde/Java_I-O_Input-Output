package JavaIO;

import java.io.*;
public class LaunchIO4 
{

	public static void main(String[] args) throws IOException 
	{
		String filePath="G:\\STS_ALL_Projects\\CoreJavaTeluskoInSTSIDE\\JavaIO\\src\\JavaFiles\\java.txt";
		FileReader reader=null;
		
		
		try
		{
			File file1=new File(filePath);
			reader=new FileReader(file1);
			char ch[]=new char[(int)file1.length()];
			reader.read(ch);
			
			for(char c:ch)
			{
				System.out.println(c);
			}
			
//			int i=reader.read();
//			//System.out.println((char)i);
//			
//			while(i!=-1)
//			{
//				System.out.print(i+" => ");
//				System.out.println((char)i);
//				i=reader.read();
//			}
			
		
	
		}
		catch(Exception e)
		{
			System.out.println("Some Problem");
		}
		finally
		{
			reader.close();
		}


	}

}
