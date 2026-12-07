/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.currencyconverter;

/**
 *
 * @author kaden
 */
public class CAD extends Currency {

    public CAD() {
    }
    @Override
    public String getname() {
        return "CAD";
    }
    @Override
    public double getrate() {
        return 1.40;
    }
           
}
