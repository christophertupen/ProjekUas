package com;

public class Laundry {

    protected String nama;
    protected float berat;
    protected int hargaPerKg = 15000;

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setBerat(float berat) {
        this.berat = berat;
    }

    public float hitungTotal() {
        return berat * hargaPerKg;
    }
}
