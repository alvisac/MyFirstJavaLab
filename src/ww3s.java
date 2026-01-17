// this is the first way to type a comment, and we use it for short comment a single line

/* now we have this way that we use it normally for larger comments for example this
that I'm typing right now, and we can write many lines and many lines


 */


//now we are going to create our first class and output

import java.sql.SQLOutput;

public class ww3s {
    public static void main(String[] args){
        System.out.println("Welcome to my first program");
        System.out.println("I'm Anthony, ");
        System.out.println("and I have 17 year old");
        System.out.println(17);
        //there's to way of using print: the first is println and the second print

        //now we are going to continue with the variables
        //STRINGS

        String name = "Anthony";
        int age = 17;
        float currentGrade = 99.9f;
        System.out.println(name);
        System.out.println(age);
        System.out.println(currentGrade);

        //we can also define a variable in this way
        String StudentQ;
        StudentQ = "Hello I'm Anthony,";
        String aget = "and I have 17 year old";
        StudentQ =  StudentQ + aget;
        System.out.println(StudentQ);

        //also we can make operations with java and defining variable
        int hola;
        hola = 78;
        float hey;
        hey = 5.8f;
        int hi = (Math.round(hey));
        hola = hola + hi;
        System.out.println(hola);



        //Java Declare Multiple Variables
        int x = 4, y= 7, z =7;
        System.out.println(x+y+z);
        //float
        float a = 6, b = 8, c = 6;
        System.out.println(a*b*c);

        //One Value to Multiple Variables
        int h, o, p;
        h = o = p = 100;
        System.out.println(h + o + p);

        int kak, jh, ik;
        kak = jh = ik = 60;
        System.out.println(kak * jh * ik);

        //final constant
        final int myNum = 15;
        final int MY_BIRTDAY = 2008;
        //WE ASSIGN FINAL CONSTANTS WHEN THE VALUE IS NOT GOING TO CHANGE NEVER


        //something's missing and are the charts
        char myGrade = 'a';
        System.out.println(myGrade);


        //REAL EXAMPLES
        int lenght = 5;
        int width = 7;
        int area;
        area = lenght * width;

        System.out.println("the len is:" + lenght);
        System.out.println("the width is:" + width);
        System.out.println("the area of the rectangle is:" + area);


        //the next topic is data types


    }
}