//Question: Input a string and update all the even positions in the string to character 'a' . Consider 0 based indexing.
package stringBuilder;

public class updateEvenPosition {
    public static void main(String[] args) {
        //String is immutable in java. it cannot be changed . so we have to create a new sring.
        String s = "Raj Sarkar";
        String t = "";
        for(int i=0; i<s.length(); i++){
            if(i%2==0){
              //  t.charAt(i) = 'a';    ye nahi hoga kiu ki String immutable hota hai.
              t +='a';
            }else{
                t += s.charAt(i);
            }
        }
        System.out.print(t);
    }
}
