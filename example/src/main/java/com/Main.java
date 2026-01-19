package com;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {

            
            ArrayList<Laundry> daftarlaundry = new ArrayList<>();

            Set<String> riwayat;
            HashSet<String> dataLaundry;

            dataLaundry = new HashSet<>();
            riwayat = dataLaundry;

            int pilihan = 0;

            do {

                while (true) {
                    try {
                        System.out.println("======== Welcome To Penss Laundry ========");
                        System.out.println("1. Reguler");
                        System.out.println("2. Express");
                        System.out.println("3. Lihat data pelanggan");
                        System.out.println("4. Keluar");
                        System.out.print("Masukkan pilihan : ");

                        pilihan = input.nextInt();
                        input.nextLine();
                        break;
                    } catch (Exception e) {
                        System.out.println("Input harus angka!");
                        input.nextLine();
                    }
                }

                switch (pilihan) {

                    case 1 -> {
                        System.out.println("=== REGULER ===");
                        Reguler r = new Reguler();

                        System.out.print("Nama pelanggan : ");
                        r.setNama(input.nextLine());

                        System.out.print("Berat (kg)      : ");
                        r.setBerat(input.nextFloat());
                        input.nextLine();

                        r.jenisLayanan();
                        System.out.println("Total : Rp " + r.hitungTotal());

                        riwayat.add(r.nama);
                        daftarlaundry.add(r);
                        break;
                    }

                    case 2 -> {
                        System.out.println("=== EXPRESS ===");
                        Express e = new Express();

                        System.out.print("Nama pelanggan : ");
                        e.setNama(input.nextLine());

                        System.out.print("Berat (kg)      : ");
                        e.setBerat(input.nextFloat());
                        input.nextLine();

                        e.jenisLayanan();
                        System.out.println("Total : Rp " + e.hitungTotal());

                        riwayat.add(e.nama);
                        daftarlaundry.add(e);
                        break;
                    }

                    case 3 -> {
                        System.out.println("== DAFTAR PELANGGAN ==");

                        if (riwayat.isEmpty()) {
                            System.out.println("Belum ada pelanggan");
                        } else {
                            for (String nama : riwayat) {
                                System.out.println("- " + nama);
                            }

                            System.out.println("\n== DETAIL TRANSAKSI ==");
                            for (Laundry l : daftarlaundry) {
                                System.out.println("Nama  : " + l.nama);
                                System.out.println("Berat : " + l.berat);
                                System.out.println("Total : Rp " + l.hitungTotal());
                                System.out.println("====================");
                            }

                            System.out.println("Jumlah pelanggan: " + riwayat.size());
                        }
                        break;
                    }
                    case 4 -> {
                        System.out.println("Terimakasih sudah mengunjungi kami");
                        break;
                    }

                    default -> {
                        System.out.println("Pilihan tidak valid!");
                        break;
                    }
                }

            } while (pilihan != 4);
        }
    }
}
