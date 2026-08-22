import java.util.Arrays;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {

        String s = "anagram";
        String k = "nagaram";

        //Arrays.sort() works on arrays, not String objects.

        char[]  arr1 = s.toCharArray();
        char[]  arr2 = k.toCharArray();


        Arrays.sort(arr1);
        Arrays.sort(arr2);

        boolean isAnagram = true;


        if(arr1.length!=arr2.length){

            System.out.println("false");
            //break can only be used inside a loop or a switch.
        }
        else{

            for(int i =0;i<arr1.length;i++){

                if(arr1[i]!=arr2[i]){

                    isAnagram = false;
                    break;
                }
            }
        }

        if(isAnagram==true){

            System.out.println("true");
        }
        else{
            System.out.println("false");
        }




    }
}

// TC = O(n log n)
// SC = O(n)
