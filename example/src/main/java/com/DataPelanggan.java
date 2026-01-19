package com;

public class DataPelanggan {

    protected String nama;
    protected String layanan;
    protected float berat;
    protected float total;

    public DataPelanggan(String nama, String layanan, float berat, float total) {
        this.nama = nama;
        this.layanan = layanan;
        this.berat = berat;
        this.total = total;
    }

    public String getNama() {
        return nama;
    }

    public String getLayanan() {
        return layanan;
    }

    public float getBerat() {
        return berat;
    }

    public float getTotal() {
        return total;
    }
}
