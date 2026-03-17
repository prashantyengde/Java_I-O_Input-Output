package JavaIO;



import java.io.*;
public class LaunchIO6 
{
	public static void main(String[] args) throws IOException 
	{
		
		String filePath="G:\\STS_ALL_Projects\\CoreJavaTeluskoInSTSIDE\\JavaIO\\src\\JavaFiles\\java.txt";
		FileReader reader =null;
		BufferedReader  br=null;
		
		try
		{
			File file1=new File(filePath);
			reader=new FileReader(file1);
			br=new BufferedReader(reader);
			
			String str=br.readLine();
			while(str!=null)
			{
				System.out.println(str);
				str=br.readLine();
			}
			
			
		}
		catch(Exception e)
		{
			System.out.println("Some problem");
		}
		finally
		{
			br.close();
		}
			
	}

}
