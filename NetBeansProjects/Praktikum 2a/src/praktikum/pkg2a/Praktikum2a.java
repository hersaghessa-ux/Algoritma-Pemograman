/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package praktikum.pkg2a;
import java.util.Scanner;
/**
 *
 * @author MASTER CORE
 */
public class Praktikum2a {
    
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        System.out.println("=== KALKURATOR SEDERHANA ===");
        System.out.print("Masukan Bilangan Pertama : ");
        double a = sc.nextDouble();
        System.out.print("Masukan bilangan Kedua : ");
        double b = sc.nextDouble();
        System.out.println();
        System.out.println("Hasil Penjumlahan ; " + (a + b));
        System.out.println("Hasil Pengurangan ; " + (a - b));
        System.out.println("Hasil Perkalian : " + (a * b));
        if (b !=0) {
        System.out.printf("Hasil Pembagian : %.4f%n", (a / b));
        } else {
            System.out.println("Hasil Pembagian : tidak bisa dibagi nol!");
        }
        sc.close();
    }
    
}
