
package computerscience30s;


public class Person
{
    
    // Properties: (things about it, adjectives, descriptors, variables, arrays)
    
    String name;
    int age;
    String gender;
    boolean alive;
    
   // Methods: (things it can do, verbs, actions, return, parameter(s))

   Person() {
       
   }
    
    
    
   void born() {
       alive  = true;
       age    = 0;
       name   = "undefined";
       gender = "undefined";
   }
   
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