import java.util.Arrays;
public class stringutils {
    public static String reverse(String s){
        StringBuilder sb = new StringBuilder();
        for(int i=s.length()-1;i>=0;i--){
            char c = s.charAt(i);
            sb.append(c);
        }
        return sb.toString();
    }

    public static String explodeString(String str) {
    StringBuilder result = new StringBuilder();
    for (int i = 1; i <= str.length(); i++) {
        result.append(str.substring(0, i));
    }
    return result.toString();
    }

    public static String Sorting(String s){
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }

    public static boolean anagrams(String s1, String s2) {
        String n_s1=Sorting(s1);
        String n_s2=Sorting(s2);
        return n_s1.equals(n_s2);
    }

    public static String swapFirstLast(String sentence) {
    String[] words = sentence.split(" ");
    StringBuilder result = new StringBuilder();
    for (int i = 0; i < words.length; i++) {
        String word = words[i];
        if (word.length() > 1) {
            char[] chars = word.toCharArray();
            char temp = chars[0];
            chars[0] = chars[chars.length - 1];
            chars[chars.length - 1] = temp;
            word = new String(chars);
        }
        result.append(word);
        if (i < words.length - 1) {
            result.append(" ");
        }
    }
        return result.toString();
    }

    public static void main(String[] args) {
        String s1="Hello";
        String s2="Baku"; 
        String s3="bacd";   
        String s4="listen";
        String s5="silent";
        System.out.println(reverse(s1));    
        System.out.println(explodeString(s2));
        System.out.println(Sorting(s3));
        System.out.println(anagrams(s4, s5));
        System.out.println(swapFirstLast("This is PP2 Fall 2021"));
    }
}
