package com;

public class Express extends Laundry implements Layanan {

    protected int biayaTambahan = 5000;

    @Override
    public float hitungTotal() {
        return berat * (hargaPerKg + biayaTambahan);
    }

    @Override
    public void jenisLayanan() {
        System.out.println("Layanan express");
    }
}
