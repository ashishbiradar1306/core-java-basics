package collection.enumeration;

import java.util.Vector;
import java.util.Enumeration;

public class EnumerationTest {
    public static void main(String[] args) {
        Vector v = new Vector();
        for (int i = 0; i < 10; i++) {
            v.addElement(i);
        }
        System.out.println(v);

        Enumeration e = v.elements();
        System.out.println("Printing even elements");
        while (e.hasMoreElements()) {
            Object o = e.nextElement();
            Integer i = (Integer) o;


            // Getting even elements one by one
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }
}
