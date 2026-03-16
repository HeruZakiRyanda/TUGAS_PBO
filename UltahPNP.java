/*
 NAMA/NOBP:HERU ZAKI RYANDA/2501081002
    DESKRIPSI:PROGRAM MENENTUKAN PNP MERAYAKN DEKADE ATAU DIES NATALIS
 */
package com.mycompany.heruzakiryanda;

/**
 *
 * @author ACER
 */
import java.util.Scanner;
public class UltahPNP {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int n, dkd;
        System.out.print("Masukan Umur PNP = ");
        n = input.nextInt();
        if(n % 10 == 0){
            dkd = n / 10;
            System.out.println("Dekade PNP Ke-"+dkd);
        }
        else {
            System.out.println("Dies Natalis PNP Ke-"+n);
        }
    }
}
