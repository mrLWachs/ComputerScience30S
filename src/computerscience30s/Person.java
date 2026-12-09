
package computerscience30s;


public class Person
{
    
    // Properties: (things about it, adjectives, descriptors, variables, arrays)
    
    String name;
    int age;
    String gender;
    boolean alive;
    
   // Methods: (things it can do, verbs, actions, return, parameter(s))

    /**
     * Constructor method is a special method that has:
     *    (1) the same name as the class (including a capital letter)
     *    (2) it has NO return type (not even the word "void")
     * 
     * These methods are called when the class is used to build (construct, 
     * instantiate) an object. We previously had a "born()" method that did 
     * this, that we changed it into this constructor method. This method 
     * "brings the person to life" meaning it is used when the class is used to  
     * 'create' a Person object. The method sets all the class properties  
     * (global variables) to their starting values ("defaults").
     */
    Person() {
        alive  = true;
        age    = 0;
        name   = "undefined";
        gender = "undefined";
    }
        
    // The method below was originally written and then deleted (commented out)
    // because the new constructor method above performs the same purpose....
    
    // void born() {
    //     name   = "undefined";
    //     gender = "undefined";
    //     age    = 0;
    //     alive  = true;        
    // }
   
   void die() {
       alive = false;
   }
   
   void birthday() {
       age++;
   }
   
   void talk() {
       if (alive) {
           System.out.println(name + " is " + age + " identifies " + gender);
       }
       else {
           System.out.println("Booooooo!");
       }
   }
    
}