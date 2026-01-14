package controller;
import service.CountService;
import model.CountResult;
import view.CountView;

public class CountController {
    private CountView view;
    private CountService service;

    public CountController(){
        view = new CountView();
        service = new CountService();
    }
    
    public void run(){
        String input = view.inputString();
        CountResult result = service.count(input);
        view.displayResult(result);
    }
    
}
