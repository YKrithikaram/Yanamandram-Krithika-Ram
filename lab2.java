import java.util.Scanner;


public class lab2 {
    public static void main(String[] args){
        Scanner input=new Scanner (System.in);

        System.out.println("Enter the num of students: ");
        int stu=input.nextInt();
        int i=1;
        while (i<=stu) {
            System.out.println("Enter the full name of student: ");
            String name = input.next();
            System.out.println("Enter the roll num: ");
            String roll = input.next();
            System.out.println("Marks in Maths: ");
            int mat = input.nextInt();
            System.out.println("Marks in Physics: ");
            int phy = input.nextInt();
            System.out.println("Marks in Java: ");
            int java = input.nextInt();
            float total = (mat+phy+java);
            float percentage = (total/300)*100;
            i++;


            System.out.println("The report card of "+name);
            System.out.println("The name of the candidate is: "+name);
            System.out.println("The roll num of the candidate is: "+roll);
            System.out.println("Marks in maths sub: "+mat);
            System.out.println("Marks in physics sub: "+phy);
            System.out.println("Marks in java sub: "+java);
            System.out.println("The total score of the cadidate is: "+total);
            System.out.println("The percentage of the candidate is: "+percentage);

            if (total>100) {
                System.out.println("The candidate is passed!!");
            }
            else {
                System.out.println("the candidate is failed!!");
            }


            

            

            
        }


    input.close();


    }
    
}