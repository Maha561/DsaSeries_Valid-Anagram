import java.util.Arrays;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {

        String s = "anagram";
        String k = "nagaram";

        //Arrays.sort() works on arrays, not String objects.

        int[]  count = new int[26];

        boolean result = true;


       if(s.length()!=k.length()){

           System.out.println("false");
       }


       for(int i =0;i<s.length();i++){

           count[s.charAt(i)-'a']++;
       }

       for(int i=0;i<k.length();i++){

           count[k.charAt(i)-'a']--;
       }

       for(int i=0;i<count.length;i++){

           if(count[i]!=0){

               result=false;
               break;
           }
       }

       if(result==true){

           System.out.println(true);
       }
       else{
           System.out.println(false);
       }












    }
}

// tc o(n)


// sc O(1)
