/** Required package class namespace */
package computerscience30s;
 
/**
 * Teacher.java - represents a Teacher. This class uses inheritance to inherit
 * the properties and methods from the Person class. This class also 
 * "associates" with the Student class by making a reference to them within 
 * the class. This is sometimes simplified as a "has a" relationship.
 *
 * @author Mr. Wachs
 * @since Dec 16, 2026, 8:50:02 AM
 */
public class Teacher extends Person
{

    // Encapsulated property, association ("has a") relationship to the 
    // Student class, an array
    private Student[] students;
    private int index;                  // Used as a index counter for the array
    private final int MAX = 100;          // Constant maximum number of students
    
    
    /**
     * Constructor for the class sets class properties
     * 
     * @param name the name for this Teacher Person
     */
    public Teacher(String name) {
        super(name, 57, "teacher");
        // Build ("instantiate") the array
        students = new Student[MAX];      // initializing the array
        index = 0;                        // initializing (set to default value)
    }
    
    /**
     * Enrolls the passed Student object to the Teacher's array (encapsulated)
     * property
     * 
     * @param student the Student object to enroll
     */
    public void enroll(Student student) {
        students[index] = student;       // Assigning the parameter to the array
        index++;                     // Advance index to the next array location
        if (index >= MAX) index = 0;      // Error check the bounds of the array
    }
    
    /**
     * This method outputs the teacher information (with the inherited talk 
     * method) and then loops through all (active) students and makes them
     * study and talk...
     */
    @Override
    public void talk() {
        super.talk();
        System.out.println("\tHere are my students...\n");
        // Loop through (traverse) the array...
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                students[i].study();
                students[i].talk();
            }
        }
    }    
    
}