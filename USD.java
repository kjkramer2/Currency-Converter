/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.currencyconverter;

/**
 *
 * @author kaden
 */
public class USD extends Currency {
    @Override
    public String getname() {
        return "USD";
    }
    @Override
    public double getrate() {
        return 1.00;
    }
}
