

class Engineering{
     
    String group;
    String period;
    char section;
    int students;
    static String collage;

    public void show()
    {
        
        System.out.println(group + " : " + period + " : " + section + " : " + students + " : " + collage + " : ");
    }

     
}

public class statickeyword{
    public static void main(String[] args)
    {
        Engineering obj1 = new Engineering();
        obj1.group = "ece";
        obj1.period = "meth";
        obj1.section = 'A';
        obj1.students = 60;
        Engineering.collage = "VELTECH";

        Engineering obj2 = new Engineering();
        obj2.group = "eee";
        obj2.period = "meth2";
        obj2.section = 'B';
        obj2.students = 60;
        Engineering.collage = "VELTECH HIGHTECH";

        Engineering.collage= "VELTECH UNIVERSITY";

        

        obj1.show();
        obj2.show();

        
    }
}
///////static method
// class Utility {
//     static void greet() { // Static method
//         System.out.println("Hello, World!");
//     }
// }

// public class Main {
//     public static void main(String[] args) {
//         Utility.greet(); // Output: Hello, World!
//     }
// }
