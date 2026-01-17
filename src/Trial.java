// If you want to add comments to your code we have to ways the first that is this, and we use it to type short comments of a single line

/*
Also we have this way that we use it normally for larger comments for examole this right now, and
also we can keep typing below
 */


//The first thing that wr are going to do is ti print a simple hello world and defining the class
public class Trial {
    public static void main(String[] args){
        System.out.println("Hello world!!!"); //we're basically going to print in the console hello world!!!


        //we can also print number for example:
        System.out.println(19);

        //now we are going to continue with the variables

        String firstName= "Anthony";
        String lastName = " Alvarado";
        firstName = firstName + lastName; //we are combining basically the strings
        System.out.println(firstName);

        //integer and float
        int age;
        age = 17;
        System.out.println("I'm " + age + " year old");

        //we can also use float
        float grade = 99.8f;
        System.out.println(grade);


        //real life example
        String studentName = "Sandro";
        int studentAge = 16;
        int studentId = 11767186;
        char studentGrade = 'A';
        System.out.println(studentName);
        System.out.println(studentAge);
        System.out.println(studentId);
        System.out.println(studentGrade);


        //if you want to calculate the area of a rectangle
         int lenght = 5;
         int width = 7;
         int area;
         area = lenght * width;
        System.out.println("the len is: " + lenght);
        System.out.println("the width is: " + width);
        System.out.println("the are of the rectangle is: " + area);

        //Primitive Data Types
       int myNum = 5;
       float myFloatNum = 5.99f;
       boolean myBool = true;
       char myLetter = 'D';
       double myDoubleNum = 5.989898989898989898;
       byte myByte = 110;
       short myShort = 1000;
       long myLong = 31313131313131313L;
        System.out.println(myNum);
        System.out.println(myFloatNum);
        System.out.println(myBool);
        System.out.println(myLetter);
        System.out.println(myDoubleNum);
        System.out.println(myByte);
        System.out.println(myShort);
        System.out.println(myLong);

        //boolean
        boolean isjavaboring = false;
        System.out.println(isjavaboring);

        //real life example data types
        int items = 40;
        float costperitem = 3.99f;
        float totalcost = items * costperitem;
        char currency = '$';
        System.out.println("the number of item is: "+ items);
        System.out.println("the cost per items is: "+costperitem+currency);
        System.out.println("the total cost is: " +totalcost+currency);


        //The var Keyword
        var myName = "pedirto";
        System.out.println(myName);
        var myAge = 17; //When using var, the compiler understands that 5 is an int.
        System.out.println(myAge);

        //var doest not work if we assing no value for example
        var x = 4;
        System.out.println(x);
    }
}