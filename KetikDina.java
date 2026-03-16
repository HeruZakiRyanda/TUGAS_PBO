/*
    NAMA/NOBP:HERU ZAKI RYANDA/2501081002
    DESKRIPSI:MENGHITUNG UANG YANG DITERIMA DINA
 */
package com.mycompany.heruzakiryanda;

/**
 *
 * @author ACER
 */
import java.util.Scanner;
public class KetikDina {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int x, bayar, sisaH, sisaU;
        bayar = 15000;
        System.out.println("Pesana yang diterima = 50 ");
        System.out.print("Masukan jumlah halaman yang telah dikerjakan : ");
        x = input.nextInt();
        sisaH = 50 - x;
        System.out.println("Sisa Halaman yang bisa dikerjakan : " +sisaH);
        bayar=15000*x;
        System.out.println("Uang yang didapat : "+bayar);
        sisaU = sisaH * 15000;
        System.out.println("Uang yang didapat : "+sisaU);
        
        
        
    }
}
