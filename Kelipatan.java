/*
    NAMA/NOBP:HERU ZAKI RYANDA/2501081002
    DESKRIPSI:PROGRAM OUTPUT KELIPATAN 11
 */
package com.mycompany.heruzakiryanda;

/**
 *
 * @author ACER
 */
import java.util.Scanner;
public class Kelipatan {
    public static void main(String[] args){
        int n, i, m, jumlah, total, rata_rata;
        Scanner input = new Scanner(System.in);
        System.out.print("Masukan Batas Awal = ");
        n = input.nextInt();
        System.out.print("Masukan Batas Akhir = ");
        m = input.nextInt();
        jumlah = 0;
        total = 0;
        if(n < m){
            for(i=n; i<=m; i++){
                if(i % 11 == 0 && i % 2 != 0){
                    System.out.print(i+" ");
                    jumlah++;
                    total = total + i;
                }
            }
        }
        else {
            for(i=n; i>=m; i--){
                if(i % 11 == 0 && i % 2 != 0){
                    System.out.print(i+" ");
                    jumlah++;
                    total = total + i;
                }
            }
        }
        rata_rata = total / jumlah;
        System.out.print("\nJumlah \t\t:"+jumlah+"\nTotal \t\t:"+total+"\nRata-rata \t:"+rata_rata);
    }
}
