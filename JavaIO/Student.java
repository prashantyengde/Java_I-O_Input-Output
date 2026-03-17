package JavaIO;

import java.io.Serializable;

//Step 1: Class must implement Serializable
class Students implements Serializable {

// serialVersionUID is recommended for version control
private static final long serialVersionUID = 1L;

private String name;
private int age;
private String course;
private transient String password; // transient = will NOT be serialized

// Constructor
public Students(String name, int age, String course, String password) {
   this.name = name;
   this.age = age;
   this.course = course;
   this.password = password;
}

@Override
public String toString() {
   return "Student { name='" + name + "', age=" + age + 
          ", course='" + course + "', password='" + password + "' }";
}
}
