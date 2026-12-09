public class paramterizedConstructor {
    public static void main(String[] args) {

        Employee e1 = new Employee(11,"Himal",10000.0f);
        Employee e2 = new Employee(12,"Janak",20000.0f);
        Employee e3 = new Employee(13,"Adarsh",30000.0f);
        Employee e4 = new Employee(14,"Prashant",40000.0f);
        e1.display();
        e2.display();
        e3.display();
        e4.display();
    }
}

class Employee {
    int id;
    String name;
    float salary;

    Employee() {
        System.out.println("-------Employee details---------");
        id = 0;
        name = "no-name";
        salary = 0.0f;
    }

    Employee(int i, String n, float s) {
        id = i;
        name = n;
        salary = s;
    }

    void display() {
        System.out.println("id = " + id);
        System.out.println("name = " + name);
        System.out.println("salary = " + salary);
        System.out.println("--------------------------------");
    }
}





