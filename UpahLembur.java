/*
    NAMA/NOBP:HERU ZAKI RYANDA/2501081002
    DESKRIPSI:PROGRAM MENENTUKAN PNP MERAYAKN DEKADE ATAU DIES NATALIS */
package com.mycompany.heruzakiryanda;

/**
 *
 * @author ACER
 */
import java.util.Scanner;
public class UpahLembur {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int n, upah = 0;
        System.out.print("Masukan Jam Lembur = ");
        n = input.nextInt();
        if(n <= 20){
            upah = 2000*n;
        }
        if(n > 20 && n <=50){
            upah = 3000*n;
        }
        if(n > 50){
            System.out.println("Jam Lembur Maksimal Hanya 50 Jam");
            upah = 3000*50;
        }
          
        System.out.println("Upah Lembur =Rp."+upah);
    }
}
