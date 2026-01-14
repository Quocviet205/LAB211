package model;
import java.util.Map;
public class CountResult {
    private Map<String, Integer> wordMap;
    private Map<Character, Integer> charMap;

    public CountResult(Map<String, Integer> wordMap, Map<Character, Integer> charMap) {
        this.wordMap = wordMap;
        this.charMap = charMap;
    }

    public Map<String, Integer> getWordMap() {
        return wordMap;
    }

    public Map<Character, Integer> getCharMap() {
        return charMap;
    }    
}
