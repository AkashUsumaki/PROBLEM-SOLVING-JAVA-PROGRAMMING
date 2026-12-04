
public class PrintAllDatatypesIntoMethod {

    byte b;
    short s;
    int i;                   //EXAMPLE OF DEFAULT CONSTRUCTOR//NoArgumentConstructor
    long l;
    float f;
    double d;
    char c;
    boolean bool;
    String text;

    // No constructor is written.
    // Java automatically provides a default constructor.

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

        PrintAllDatatypesIntoMethod obj =
            new PrintAllDatatypesIntoMethod();

        obj.printDataTypes();
    }
}
