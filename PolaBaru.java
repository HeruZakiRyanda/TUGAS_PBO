/*
    NAMA/NOBP:HERU ZAKI RYANDA/2501081002
    DESKRIPSI:PROGRAM BUAT POLA PAKAI BINTANG DAN 0 
*/

package com.mycompany.heruzakiryanda;

/**
 *
 * @author ACER
 */
import java.util.Scanner;
public class PolaBaru {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int n, i, j;
        System.out.print("Masukan Angka = ");
        n = input.nextInt();
        
        for(i = 1; i<=n; i++){
            for(j=1; j<=n; j++){
            if(i == 1 || i == n){
                System.out.print("0 ");
            }
            else if(i == j ){
                System.out.print("0 ");
            }
            else {
                System.out.print("* ");
            }
            
            }
            System.out.println();
        }
                
    }
}
