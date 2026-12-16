/*  Name:Eli Brillante
    Assignment: House Project Midterm
    Date:12/16/26
 */


public class HouseRunner
{
    public static void main(String[] args)
    {
        
        //create 3 house objects (one with default values)
        House houseOne = new House();
        House houseTwo = new House("712 that one street that is a street", true, 3, 3520);
        House houseThree = new House("5671 that other street", false, 4, 4295);
        //compare two houses to each other and print the result
        System.out.println(houseOne.equals(houseTwo));
        //print one of the houses' instance variables
        System.out.println(houseOne.getBedrooms());
        //change an instance variable for one of the houses
        houseTwo.setSqFeet(10000000);
        //print one of the houses' descriptions
        System.out.println(houseThree.toString());


    }
}

/* Question 1: Methods and Control Structures—
* You’ll be asked to write program code to create objects
* of a class and call methods, and satisfy method specifications
* using expressions, conditional statements, and iterative statements.
*/

/* Question 2: Class Design— 
* You’ll be asked to write program code to define
* a new type by creating a class and satisfy method
* specifications using expressions, conditional statements,
* and iterative statements. 
*/
