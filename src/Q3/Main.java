package Q3;

public class Main {
    public static void main(String[] args) {


        Repository<Student> students = new Repository<>();
        students.addNewObject(new Student("sonia",28352,20));
        students.displayAll();
        students.count();



        Repository<Course> courses = new Repository<>();
        courses.addNewObject(new Course("OOP",81154,4));
        courses.displayAll();
        courses.count();
        Repository<Product> products = new Repository<>();
        products.addNewObject(new Product("laptop",25,"electronic device",1000000));
        products.displayAll();
        products.count();


    }
}
