import Q1.Container;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //first container that store string value of name
        Container<String>studentName=new Container<>();
        studentName.save("MUNYEMANZI");
        System.out.println(" Student name :" + studentName.retrieve());
         // second container that store int value of age
        Container<Integer>studentAge= new Container<>();
        studentAge.save(27);
        System.out.println(" Student age :" + studentAge.retrieve());
        //third container that store double value of GPA
        Container<Double>studentGPA=new Container<>();
        studentGPA.save(4.0);
        System.out.println("Student GPA: " + studentGPA.retrieve());







    }
}