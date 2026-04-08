package com.teamrocket.app.golfstrokes;

class Hole{

    private Byte number;
    private byte par;

    Hole(Byte number, Byte par) {
        this.number = number;
        this.par = par;
    }


    public Byte getNumber() {
        return this.number;
    }

    public byte getPar() {
        return this.par;
    }

    String ToString() {
        return "hole" + this.number + "(par " + this.par + " ) ";
    }

    
 
}