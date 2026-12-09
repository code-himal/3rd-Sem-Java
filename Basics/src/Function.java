public class Function {
    public static void main(String[] args) {
        greeting();
        sumattion(2,4);
        subtraction(4, 4);

        Function f = new Function();
        f.nonstaticmethod();
        multi();
    }

    public static void greeting(){   //no return no parameter
        System.out.println("Hello World");
    } // no params no return

    public static void sumattion(int a,int b){ //no return yes params
        int sum =a+b;
        System.out.println(sum);
    }

    public static int subtraction(int a,int b){ //yes return yes params
        int sub =a-b;
        System.out.println(sub);
        return sub;
    }

    public static void multi(){ //yes return no params
        int a = 10;
        int b = 20;

        int result = a * b;

        System.out.println("Multiplication = " + result);
        return;
    }

    public  void nonstaticmethod(){   //if no static is written we should make new object like in line 7 and 8
        System.out.println("Hello World");
    }
}


