public class ConstructorOverloading {
    public static void main(String[] args) {
        Student s = new Student(12,"himal","bkt");
        s.roll=66;
        s.name="himaliii";
        s.display();
    }
}
    class Student {
        int roll;
        String name;
        String address;

        Student() {
            System.out.println("-------Student details---------");
            roll =2;
            name ="himal";
            address ="ktm";
        }
        Student(int r,String n,String a){
            roll=r;
            name=n;
            address=a;
        }

        void display() {
            System.out.println("roll = " + roll);
            System.out.println("name = " + name);
            System.out.println("address = " + address);
            System.out.println("--------------------------------");
        }
    }


