/* 

Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license 

Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template 

*/ package com.parabox.model;

public abstract class Entité {
    protected int col;
    protected int row;

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public void setCol(int col) {
        this.col = col;
    }
}