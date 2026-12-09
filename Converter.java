/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.currencyconverter;

import java.text.DecimalFormat;

/**
 *
 * @author kaden
 */
public class Converter {
    Currency[] currency  = {new USD(), new Euros(), new Yen(), new CAD()};
    String[] currency1 = {"Pound", "Yuan", "CHF - Swiss Franc", "AUD - Australian Dollar", "DKK - Danish Krone", "XCD - East Carribean Dollar"};
    double[] rate1 = {0.77, 6.67, 0.85, 1.52, 6.89, 2.67};
    private double rate;
    private double torate;
    private double usd;
    private double conversion;
    private int count;
    private String history = "";
    private DecimalFormat df, yen;
    public double Converter(double money, String sign1, String sign2) {
         df = new DecimalFormat("0.00");
         yen = new DecimalFormat("0");
              
    // money conversions
    for (int i = 0; i < currency.length; i++) {
        if (sign1.equals(currency[i].getname()))
            rate = currency[i].getrate();
            
        if (sign2.equals(currency[i].getname()))
            torate = currency[i].getrate();
    
    }
    for (int i = 0; i < currency1.length; i++) {
        if (sign1.equals(currency1[i]))
            rate = rate1[i];
        
        if (sign2.equals(currency1[i]))
            torate = rate1[i];
    }
        count += 1;
        usd = money / rate;
        conversion = usd * torate;
        if (sign2.equals("Yen")){
            conversion = (int) conversion;
            history += "" + df.format(money) + " " + sign1 + " Converted to " + yen.format(conversion) + " " + sign2 + "\n";
        }
        else
            history += "" + df.format(money) + " " + sign1 + " .Converted to " + df.format(conversion) + " " + sign2 + "\n";
        
        return conversion;
    }
    public String toHistory() {
        if (count <= 0) {
            return "No History yet";
        }
        return history; 
    }
}
    
