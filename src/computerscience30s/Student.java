/** Required package class namespace */
package computerscience30s;
 
/**
 * Student.java - represents a student. This class uses inheritance to inherit
 * the properties and methods from the Person class. This means the Student
 * class is the child (sub-class) of the parent class Person (super class, 
 * base class). This is sometimes simplified to a "is a" relationship (means 
 * that "Student is a Person")
 *
 * @author Mr. Wachs
 * @since Dec 11, 2026, 9:20:53 AM
 */
public class Student extends Person 
{

    /**
     * This property of the Student class represents a Book object (this object 
     * "has a" relationship (association) or "usage" with the Student class
     * (means "Student has a Book")
     */
    public Book book;
    private int number;
    private double average;
    
    
    public Student() {
        
    }
    
    /**
     * Constructor for the class, sets the class properties (including the
     * properties it inherited form the super or parent class)
     * 
     * @param name the name for this student person
     * @param age the age for this student person
     * @param gender the gender for this student person
     * @param number the student number for this student
     */
    public Student(String name, int age, String gender, int number) {
        // The keyword "super" is a reference to the "super class" (in this
        // case is "Person) and you can use the keyword to change properties
        // (but not encapsulated/private ones) and call methods
        super.name = name;
        super.gender = gender;
        // Because age is "private" (or encapsulated) in the parent (Person)
        // class, we cannot access it directly, instead we will call a 
        // public method that modifies this property
        for (int i = 0; i < age; i++) {
            super.birthday();
        }
        // "this" is an explicit reference to "this class"
        this.number = number;
        average = 0.0;
        book = new Book();
    }
    
}