/*
    NAMA/NOBP:HERU ZAKI RYANDA/2501081002
    DESKRIPSI:PROGRAM MASUKAN BILANGAN GENAP
 */
package com.mycompany.heruzakiryanda;

/**
 *
 * @author ACER
 */
import java.util.Scanner;
public class Genap {
    public static void main(String[] args){
        int n;
        Scanner input = new Scanner(System.in);
        System.out.print("Masukan Angka Genap = ");
        n = input.nextInt();
        while(n % 2 != 0){
            System.out.println("Tolong Masukan Angka Genap");
            System.out.print("Masukan Angka Genap = ");
            n = input.nextInt();
        }
        n = n + 1;
        System.out.println(n);
    }
}
