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
import javafx.scene.control.ComboBox;
/**
 *
 * @author kaden
 */
public class currencypane extends GridPane {
    // Setting up the interface
    private Label conversion;
    private TextField currency;
    private Converter convert;
    private ComboBox<String> currencysign, currencysign1;
    
    public currencypane() {
        convert = new Converter();
        Font font = new Font(18);
        currencysign1 = new ComboBox<>();
        for (int i = 0; i < convert.currency.length; i++) {
            currencysign1.getItems().addAll(convert.currency[i].getname());
        }
        currencysign1.setValue("USD");
        currencysign = new ComboBox<>();
        for (int i = 0; i < convert.currency.length; i++) {
            currencysign.getItems().addAll(convert.currency[i].getname());
        }
        currencysign.setValue("Euros");
        currencysign.setStyle("-fx-font-stize: 18px;");
        
        Label input = new Label("Enter amount:");
        input.setFont(font);
        GridPane.setHalignment(input, HPos.RIGHT);
        
        Label output = new Label("Conversion:");
        output.setFont(font);
        GridPane.setHalignment(output, HPos.RIGHT);
        
        conversion = new Label("--------");
        conversion.setFont(font);
        GridPane.setHalignment(conversion, HPos.RIGHT);
              
       currency = new TextField();
       currency.setFont(font);
       currency.setPrefWidth(75);
       currency.setAlignment(Pos.CENTER);
       currency.setOnAction(this::converter);
       //setting background
       setAlignment(Pos.CENTER);
       setHgap(20);
       setVgap(10);
       setStyle("-fx-background-color: purple");
       // adding everything to the interface
       add(input, 0, 0);
       add(currency,1, 0);
       add(currencysign1, 2, 0);
       add(output, 0, 1);
       add(conversion, 1, 1);
       add(currencysign, 2, 1);
       
       
                
    }
    
    public void converter(ActionEvent event){
        //Makes the Action event from typing in amount happen
        convert = new Converter();
        DecimalFormat df = new DecimalFormat("0.00");
        double currencyamount = Double.parseDouble(currency.getText());
        double convertamount = convert.Converter(currencyamount,currencysign1.getValue(), currencysign.getValue());
        conversion.setText(df.format(convertamount) + "");
        
    }
            
}
