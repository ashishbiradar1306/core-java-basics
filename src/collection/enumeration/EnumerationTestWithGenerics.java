package collection.enumeration;

import java.util.Vector;
import java.util.Enumeration;
import java.util.Iterator;

public class EnumerationTestWithGenerics {
    public static void main(String[] args) {
        Vector<Integer> v = new Vector<Integer>();
        for (int i = 0; i <= 10; i++) {
            v.addElement(i);
        }
        System.out.println(v);

        Enumeration e = v.elements();
        while (e.hasMoreElements()) {
            Integer i = (Integer) e.nextElement();
            System.out.println(i);
        }

        System.out.println("Printing even elements");
        Enumeration en = v.elements();
        while (e.hasMoreElements()) {
            Integer il = (Integer) e.nextElement();
            if (il % 2 == 0) {
                System.out.println(il);
            }
        }
    }
}


