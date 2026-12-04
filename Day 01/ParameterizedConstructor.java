
public class ParameterizedConstructor {

    byte b;
    short s;
    int i;
    long l;
    float f;
    double d;
    char c;
    boolean bool;
    String text;

    // Parameterized constructor
    public ParameterizedConstructor(
        byte b, short s, int i, long l,
        float f, double d, char c,
        boolean bool, String text) {

        this.b = b;
        this.s = s;
        this.i = i;
        this.l = l;
        this.f = f;
        this.d = d;
        this.c = c;
        this.bool = bool;
        this.text = text;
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

        ParameterizedConstructor obj =
            new ParameterizedConstructor(
                (byte) 100,
                (short) 30000,
                100000,
                10000000000L,
                12.5f,
                123.456789,
                'A',
                true,
                "Hello Java"
            );

        obj.printDataTypes();
    }
}
