package JavaIO;

import java.io.*;

class Student implements Serializable
{
	private int id;
	private String name;
	transient private int age;

	public Student(int id, String name, int age) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
	}
	public void disp()
	{
		System.out.println("id "+ id);
		System.out.println("name "+ name);
		System.out.println("age "+ age);
		
	}

}
public class LaunchIO {

	public static void main(String[] args) {
		
//		Student stu1 =new Student(1, "Rohan", 16);
//		stu1.disp();
		try 
		{
//			FileOutputStream fos=new FileOutputStream("G:\\STS_ALL_Projects\\CoreJavaTeluskoInSTSIDE\\JavaIO\\src\\JavaFiles\\serial.txt");
//			BufferedOutputStream bos=new BufferedOutputStream(fos);
//			ObjectOutputStream oos=new ObjectOutputStream(bos);
//			
//			oos.writeObject(stu1);
//			System.out.println("Please check the file to see serialized object");
//			oos.close();
//			fos.close();
			FileInputStream fis=new FileInputStream("G:\\STS_ALL_Projects\\CoreJavaTeluskoInSTSIDE\\JavaIO\\src\\JavaFiles\\serial.txt");
			BufferedInputStream bis=new BufferedInputStream(fis);
			ObjectInputStream ois=new ObjectInputStream(bis);
			
			Student st=(Student) ois.readObject();
			st.disp();
			
			ois.close();
			fis.close();
		} 
		catch (FileNotFoundException e) 
		{
			
			e.printStackTrace();
		} 
		catch (IOException e) 
		{
			
			e.printStackTrace();
		} 
		catch (ClassNotFoundException e) 
		{
			
			e.printStackTrace();
		}
		

	}

}
