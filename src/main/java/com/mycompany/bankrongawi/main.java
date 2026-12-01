/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bankrongawi;

import java.util.Scanner;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author USER
 */
class Nasabah {

    private String nama;
    private int saldo;
    private int pin;

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }

    public int getSaldo() {
        return saldo;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    public int getPin() {
        return pin;
    }

    public void transferSaldo() {
        System.out.println("segera hadir:)");
    }

    public void showProfile() {
        System.out.println("==================");
        System.out.println("Nama : " + nama);
        System.out.println("Saldo : RP." + saldo);
        System.out.println("Pin : ******/" + pin);
        System.out.println("==================");
    }

    public void tambahSalo(int plusSal) {
        this.saldo += plusSal;
    }

    public void ambilSaldo(int minusSal) {
        this.saldo -= minusSal;
    }

    public void replacePin(int pinBaru) {
        this.pin = pinBaru;
    }

    public boolean perifikasiPin(int pinLama) {
        if (pinLama == this.pin) {
            return true;
        } else {
            return false;
        }
    }
}

public class main {

    public static void User__showProfile(Nasabah nasabah) throws InterruptedException {
        nasabah.showProfile();
        TimeUnit.SECONDS.sleep(3);
    }

    public static void User__isiSaldo(Nasabah nasabah) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n# ======= #\n"
                + "Masukan jumblah yang ingin kamu tambahkan :");
        try {
            int inputSaldo = scanner.nextInt();
            if (inputSaldo <= 0) {
                throw new Exception();
            }
            System.out.println("input ditrima tunggu proses ......");
            nasabah.tambahSalo(inputSaldo);
            nasabah.showProfile();
            TimeUnit.SECONDS.sleep(3);
        } catch (Exception e) {
            System.out.println("input harus agka dan lebih besar dari 0 dan tidak boleh kosong!");
        }
        nasabah.showProfile();
        TimeUnit.SECONDS.sleep(3);
    }

    public static void User_tarikSaldo(Nasabah nasabah) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n# ======= #\n"
                + "Masukan jumblah yang ingin kamu ambil:");
        try {
            int inputSaldo = scanner.nextInt();
            if (inputSaldo <= 0) {
                throw new Exception();
            }
            System.out.println("input ditrima tunggu proses ......");
            nasabah.ambilSaldo(inputSaldo);
        } catch (Exception e) {
            System.out.println("input harus agka dan lebih besar dari 0 dan tidak boleh kosong!");
        }
        nasabah.showProfile();
        TimeUnit.SECONDS.sleep(3);
    }

    public static void User__replacePin(Nasabah nasabah) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Masukan pin lama anda : ");
        if (nasabah.perifikasiPin(scanner.nextInt()) == true) {
            System.out.println("pin benar! masukan pin baru : ");
            nasabah.replacePin(scanner.nextInt());
            System.out.println("input ditrima! sedang di proses.....");
            TimeUnit.SECONDS.sleep(1);
            nasabah.showProfile();
        } else {
            System.out.println("pin salah!");
        }
        TimeUnit.SECONDS.sleep(3);
    }

    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        
        Nasabah nasabah1 = new Nasabah();
        nasabah1.setNama("Randi");
        nasabah1.setSaldo(200000);
        nasabah1.setPin(270445);
        nasabah1.showProfile();

        boolean status = false;
        while (status == true) {
            System.out.println("===================\n"
                    + "Selamat datang di BANK RONGAWI\n"
                    + "Moto Kami: Melayani segenap hati demi negri\n"
                    + "apa yang anda ingin lakukan:\n"
                    + "1.Cek Profile\n"
                    + "2.Isi Saldo\n"
                    + "3.Ambil Uang\n"
                    + "4.Ganti Pin\n"
                    + "5.Keluar\n"
                    + "===================");
            System.out.print("Jawaban : ");

            switch (scanner.nextInt()) {
                case 1:
                    User__showProfile(nasabah1);
                    TimeUnit.SECONDS.sleep(3);
                    break;
                case 2:
                    User__isiSaldo(nasabah1);
                    break;
                case 3:
                    User_tarikSaldo(nasabah1);
                    break;
                case 4:
                    User__replacePin(nasabah1);
                    break;
                case 5:
                    status = false;
                    break;
            }
        }
    }
}
