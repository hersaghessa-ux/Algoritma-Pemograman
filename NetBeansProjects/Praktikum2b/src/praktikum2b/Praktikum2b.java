/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package praktikum2b;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
/**
 *
 * @author MASTER CORE
 */
public class Praktikum2b {
public static void main(String[] args) throws IOException{
BufferedReader br = new BufferedReader (new InputStreamReader(System.in));
    System.out.print("Masukan Nama Anda : ");
    String nama = br.readLine ();
    System.out.print("Masukan Umur Anda : ");
    int umur = Integer.parseInt(br.readLine());
    System.out.print("Masukan Nilai ipk : ");
    double ipk = Double.parseDouble(br.readLine());
    System.out.println();
    System.out.println("=====DATA MAHASISWA=====");
    System.out.println(" Nama : " + nama );
    System.out.println("Umur : " + umur + "tahun");
    System.out.printf("ipk : %.2f%n", ipk);
    br.close();
    




}
    
}
