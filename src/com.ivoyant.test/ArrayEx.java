//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package week_2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class ArrayListPractice {
    public ArrayListPractice() {
    }

    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList();
        names.add("Dhanush");
        names.add("Nasir");
        System.out.println("ArrayList after adding elements: " + String.valueOf(names));
        System.out.println("First element: " + (String)names.get(0));
        names.remove("Alice");
        System.out.println("After removing 'Alice': " + String.valueOf(names));
        System.out.println("\nIterating using for-loop:");

        for(int i = 0; i < names.size(); ++i) {
            System.out.println((String)names.get(i));
        }

        System.out.println("\nIterating using enhanced for-loop:");
        Iterator var4 = names.iterator();

        while(var4.hasNext()) {
            String s = (String)var4.next();
            System.out.println(s);
        }

        names.add("Gagan");
        names.add("Sujan");
        System.out.println("\nBefore Sorting: " + String.valueOf(names));
        Collections.sort(names);
        System.out.println("After Sorting: " + String.valueOf(names));
    }
}
