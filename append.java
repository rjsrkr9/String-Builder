//Question: Append anything in String Builder
package stringBuilder;

public class append {
public static void main(String[] args) {

StringBuilder s = new StringBuilder("Abc");
System.out.println(s);
s.append(35);
System.out.println(s);
s.append('*');
System.out.println(s);
s.append("xyz");
System.out.println(s);

char[] ch = {'r', 'a', 'g'};
s.append(ch);
System.out.println(s);

//int[] arr = {1,2,3,4,5);
//s.append(arr);
//System.out.println(s);  // does not work, address is appendedI

StringBuilder t = new StringBuilder("pqr");
s.append(t);
System.out.println(s);

// += "fowf"; // not possible

}

}


