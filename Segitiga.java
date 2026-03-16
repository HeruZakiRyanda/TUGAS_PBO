/*
    NAMA/NOBP:HERU ZAKI RYANDA/2501081002
    DESKRIPSI:PROGRAM BUAT POLA SEGITIGA
 */
package com.mycompany.heruzakiryanda;

/**
 *
 * @author ACER
 */
import java.util.Scanner;
public class Segitiga {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int n, i, j, k;
        System.out.print("Masukan Angka = ");
        n = input.nextInt();
        for(i=n; i>=1; i--){
            for(j=1; j<i; j++){
                System.out.print(" ");
            }
            for(k=i;k<=n; k++){
                System.out.print(k);
            }
            
            System.out.println();
        }
    }
}
