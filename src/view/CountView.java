package view;

import java.util.Scanner;
import model.CountResult;
public class CountView {
    private Scanner sc = new Scanner(System.in);
    
    public String inputString(){
        System.out.print("Enter a string: ");
        return sc.nextLine();
    }
    public void displayResult(CountResult result){
        System.out.println("Number of letter: "+result.getWordMap());
        System.out.println("Number of character: "+result.getCharMap());
    }
}
