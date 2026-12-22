/* 
 *
Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license 
 *
Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template 
 *
*/ package com.parabox.model;

public final class Goal extends Entité {
    public Goal(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int row() {
        return getRow();
    }

    public int col() {
        return getCol();
    }
}
