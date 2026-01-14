package service;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringTokenizer;
import model.CountResult;
public class CountService {
    public CountResult count(String input){
    Map<String, Integer> wordMap = new LinkedHashMap<>();
    Map<Character, Integer> charMap = new LinkedHashMap<>();
    
    //Dem tu
    StringTokenizer st = new StringTokenizer(input);
while (st.hasMoreTokens()) {
    String word = st.nextToken().toLowerCase();
    wordMap.put(word, wordMap.getOrDefault(word, 0) + 1);
    }
    //Dem cac ki tu bo qua khoang trang
    for(char c: input.toLowerCase().toCharArray()){
        if(c != ' '){
            charMap.put(c, charMap.getOrDefault(c, 0)+1);
        }
    }
    return new CountResult(wordMap, charMap);
    }
}
