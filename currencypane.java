/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.currencyconverter;

import com.mycompany.currencyconverter.Converter;
import javafx.geometry.Pos;
import javafx.geometry.HPos;
import javafx.event.ActionEvent;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import java.text.DecimalFormat;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
/**
 *
 * @author kaden
 */
public class currencypane extends GridPane {
    // Setting up the interface
    private TextField currency, conversion;
    private Converter convert;
    private ComboBox<String> currencysign, currencysign1;
    private Button history, confirm;
    
    public currencypane() {
        convert = new Converter();
        Font font = new Font(14);
        currencysign1 = new ComboBox<>();
        for (int i = 0; i < convert.currency.length; i++) {
            currencysign1.getItems().addAll(convert.currency[i].getname());
        }
        for (int i = 0; i < convert.currency1.length; i++) {
             currencysign1.getItems().addAll(convert.currency1[i]);
        }
        currencysign1.setValue("USD");
        currencysign1.setStyle("-fx-font-size: 14px;");
        currencysign = new ComboBox<>();
        for (int i = 0; i < convert.currency.length; i++) {
            currencysign.getItems().addAll(convert.currency[i].getname());        
        }
        for (int i = 0; i < convert.currency1.length; i++) {
             currencysign.getItems().addAll(convert.currency1[i]);
        }
        currencysign.setValue("Euros");
        currencysign.setStyle("-fx-font-size: 14px;");
        
        history = new Button("Check past conversions");
        confirm = new Button("Convert");
        confirm.setOnAction(this::converter);
        history.setOnAction(this::showHistory);
        confirm.setFont(font);
        history.setFont(font);
        
        Label title = new Label("Currency Converter");
        title.setFont(Font.font(30));
        GridPane.setHalignment(title, HPos.CENTER);
        title.setAlignment(Pos.CENTER);
        
        Label input = new Label("Enter amount:");
        input.setFont(font);
        GridPane.setHalignment(input, HPos.RIGHT);
        
        Label output = new Label("Conversion:");
        output.setFont(font);
        GridPane.setHalignment(output, HPos.RIGHT);
        
        conversion = new TextField("--------");
        conversion.setFont(font);
        GridPane.setHalignment(conversion, HPos.RIGHT);
        conversion.setEditable(false);
              
       currency = new TextField();
       currency.setFont(font);
       currency.setPrefWidth(75);
       currency.setAlignment(Pos.CENTER);
      
 
       //setting background
       setAlignment(Pos.TOP_CENTER);
       setHgap(20);
       setVgap(10);
       setStyle("-fx-background-color: purple");
       // adding everything to the interface
       add(title, 0, 0, 2, 1);
       add(input, 0, 1);
       add(currency,1, 1);
       add(currencysign1, 2, 1);
       add(output, 0, 2);
       add(conversion, 1, 2);
       add(currencysign, 2, 2);
       add(confirm, 0, 3);
       add(history,1,3);
       
       
                
    }
    
    public void converter(ActionEvent event){
        //Makes the Action event from typing in amount happen
        DecimalFormat df = new DecimalFormat("0.00");
        DecimalFormat yen = new DecimalFormat("0"); 
        try {
            double currencyamount = Double.parseDouble(currency.getText());
            double convertamount = convert.Converter(currencyamount,currencysign1.getValue(), currencysign.getValue());
            if (currencysign.getValue().equals("Yen")) {
                convertamount = (int) convertamount;
                conversion.setText(yen.format(convertamount) + "");
        }
            else
                conversion.setText(df.format(convertamount) + "");
        }
       catch (NumberFormatException e) {
        conversion.setText("Please enter a number");
} 
    }
        
    
    public void showHistory(ActionEvent eventhow) {
        Stage stage = new Stage();
        
        Label hist = new Label("Conversion History");
        
        TextArea ta = new TextArea();
        ta.setText(convert.toHistory());
        ta.setEditable(false);
        VBox root = new VBox(hist, ta);
        
        Scene scene = new Scene(root, 300, 600);
        
        stage.setTitle("Conversion History");
        stage.setScene(scene);
        stage.show();
    
}
}
