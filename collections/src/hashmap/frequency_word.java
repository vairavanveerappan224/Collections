package hashmap;

import java.awt.print.Book;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import java.util.HashMap;

public class frequency_word {
    public static void main(String[] args) {
//method 1
        String paragraph = "Java is simple and Java is powerful and Java is popular";
        String[] words = paragraph.split(" ");
        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            if (wordCount.containsKey(word)) {
                // If word already exists, increase count
                wordCount.put(word, wordCount.get(word) + 1);
            } else {
                // Add new word with count 1
                wordCount.put(word, 1);
            }
        }
        System.out.println(wordCount);




// ------------------------------------------------------------------------------------------ 
//method 2

//        HashMap<Integer, String> map = new HashMap<Integer, String>();
//        map.put(1, "Java is simple and Java is powerful and Java is popular");
//        for (Map.Entry<Integer, String> m : map.entrySet()) {
//            String[] words = m.getValue().split(" ");
//            System.out.println(Arrays.toString(words));
//
//            int count = 0;
//            for (int i = 0; i < words.length; i++) {
//                boolean visit=false;//to remove duplicate the boolean flag is used
//                for(int k=0;k<i;k++)//take alrady visit with respect to the i
//                {
//
//                    if(words[i].equalsIgnoreCase(words[k]))
//                    {
//                        visit=true;
//                        break;
//                    }
//
//                }
//                if(visit) continue;//if true skipped
//                for (int j = 0; j < words.length; j++) {
//                    if (words[i].equalsIgnoreCase(words[j])) {
//                        count++;
//
//                    }
//
//                }
//                System.out.println(words[i] + " " + count);
//                count = 0;
//
//            }
//        }
    }
}
