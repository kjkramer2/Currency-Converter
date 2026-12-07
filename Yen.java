/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.currencyconverter;

/**
 *
 * @author kaden
 */
public class Yen extends Currency {

    @Override
    public String getname() {
        return "Yen";
    }

    @Override
    public double getrate() {
        return 155.0;
    }
    
}
