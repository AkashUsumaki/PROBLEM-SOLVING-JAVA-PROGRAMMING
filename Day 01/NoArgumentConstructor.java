
public class NoArgumentConstructor {

    byte b;
    short s;
    int i;
    long l;
    float f;
    double d;
    char c;
    boolean bool;
    String text;

    // No-argument constructor
    public NoArgumentConstructor() {

        b = 100;
        s = 30000;
        i = 100000;
        l = 10000000000L;
        f = 12.5f;
        d = 123.456789;
        c = 'A';
        bool = true;
        text = "Hello Java";
    }

    public void printDataTypes() {

        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("char: " + c);
        System.out.println("boolean: " + bool);
        System.out.println("String: " + text);
    }

    public static void main(String[] args) {

        NoArgumentConstructor obj =
            new NoArgumentConstructor();

        obj.printDataTypes();
    }
}
