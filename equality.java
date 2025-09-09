//Question: ALL ABOUT EQUALITY: 'equals()' [Like Structural equality]  &  '==' [Like physical equality]
package stringBuilder;

public class equality {
    public static void main(String[] args) {
        String s = "abcd";
        String t = "abcd";
        String u = "ab";
        u += "cd";
        System.out.println(s);
        System.out.println(t);
        System.out.println(u);
        System.out.println(s==t);         // Check the location of two pointers.  OUTPUT: true
        System.out.println(s==u);         // OUTPUT: false 
        System.out.println(s.equals(t));  // Check the contained elements.  OUTPUT: true
        System.out.println(s.equals(u));  // OUTPUT: true
    }
}
