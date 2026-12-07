/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.currencyconverter;

/**
 *
 * @author kaden
 */
public class Converter {
    Currency[] currency  = {new USD(), new Euros(), new Yen(), new CAD()};
    private double rate;
    private double torate;
    private double usd;
    public double Converter(double money, String sign1, String sign2) {
    // money conversions
    for (int i = 0; i < currency.length; i++) {
        if (sign1.equals(currency[i].getname()))
            rate = currency[i].getrate();
        
        if (sign2.equals(currency[i].getname()))
            torate = currency[i].getrate();
    
    }
        usd = money / rate;
        
        return usd * torate;
    }
}
    
