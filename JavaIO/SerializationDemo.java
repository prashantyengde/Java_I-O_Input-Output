package JavaIO;

import java.io.*;



public class SerializationDemo {

 static final String FILE_PATH = "student.txt";

 // ✅ SERIALIZATION — Object → File
 public static void serialize(Students student) {
     try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("G:\\STS_ALL_Projects\\CoreJavaTeluskoInSTSIDE\\JavaIO\\src\\JavaFiles\\student.txt"))) {
         
         oos.writeObject(student);
         System.out.println("✅ Serialization successful!");
         System.out.println("Object saved: " + student);

     } catch (IOException e) {
         System.out.println("❌ Serialization failed: " + e.getMessage());
     }
 }

 // ✅ DESERIALIZATION — File → Object
 public static void deserialize() {
     try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("G:\\STS_ALL_Projects\\CoreJavaTeluskoInSTSIDE\\JavaIO\\src\\JavaFiles\\student.txt"))) {
         
         Students student = (Students) ois.readObject();
         System.out.println("\n✅ Deserialization successful!");
         System.out.println("Object loaded: " + student);
         // Note: password will be null because it was transient

     } catch (IOException | ClassNotFoundException e) {
         System.out.println("❌ Deserialization failed: " + e.getMessage());
     }
 }

 public static void main(String[] args) {
     // Create object
     Students student = new Students("Rahul", 22, "Java Development", "secret123");

     // Serialize
     serialize(student);

     // Deserialize
     deserialize();
 }
}
