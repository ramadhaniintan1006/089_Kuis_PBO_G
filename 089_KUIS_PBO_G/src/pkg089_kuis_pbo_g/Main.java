/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg089_kuis_pbo_g;

import java.util.InputMismatchException;
import java.util.Scanner;
import Resepsionis.ProfilTamu;
import Resepsionis.Reservasi;
import Resepsionis.KamarDeluxe;
import Resepsionis.KamarStandar;
import Resepsionis.KamarSuite;
import Resepsionis.LayananEksklusif;
import Resepsionis.DataTidakValidException;


/**
 *
 * @author Lab Informatika
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Reservasi[] antrean = new Reservasi[100];
        int JumlahSukses = 0;
        boolean isRunning = true;
        
        System.out.println("===== Resepsionis OOP Hotel =======");
        while(isRunning&&JumlahSukses<100){
            System.out.println("\n----- Input Reservasi ke - "+(JumlahSukses+1)+"------");
            try{
                System.out.println("Kode Booking (Awali 'HTL'):");
                String Kode = input.nextLine();
                System.out.println("NIK :");
                double nik = input.nextDouble();
                System.out.println("Nama :");
                String nama = input.nextLine();
                System.out.println("Nomor Telepon :");
                double no = input.nextDouble();
                System.out.println("Lama Menginap :");
                double LamaMenginap = input.nextDouble();
                System.out.println("Tipe Kamar (1=Standar, 2=Deluxe, 3=Suite)");
                int Tipe = input.nextInt();
                input.nextLine();
                
                ProfilTamu profil = new ProfilTamu(nik,nama,no);
                if(Tipe==1){
                    antrean[JumlahSukses]=new KamarStandar(Kode,profil,LamaMenginap);
                }
                else if(Tipe==2){
                    antrean[JumlahSukses]=new KamarDeluxe(Kode,profil,LamaMenginap);
                }
                else if(Tipe==3){
                    antrean[JumlahSukses]=new KamarSuite(Kode,profil,LamaMenginap);
                }
                else{
                    throw new DataTidakValidException("Pilihan tipe kamar tidak terdaftar");
                }
                JumlahSukses++;
                System.out.println("[INFO] Kamar Berhasil di booking");
               
            }
            catch(DataTidakValidException e){
                System.out.println("\n[DITOLAK]+e.getMassage");
            }
            catch(InputMismatchException e){
                System.out.println("\n[ERROR SISTEM] input NIK , Nomor Telepon , Lama Menginap , dan Tipe Kamar harus berupa angka");
                input.nextLine();
            }
            catch(Exception e){
                System.out.println("\n[FATAL] Kesalahan sistem tak terduga");
                input.nextLine();
            }
            
            System.out.println("\n Booking kamar lain (y/n) : ");
            if(input.nextLine().equalsIgnoreCase("n")){
                isRunning=false;
            }
        }
        
        System.out.println("========================================");
        System.out.println("          Rekapitulasi Booking          ");
        System.out.println("========================================");
        if(JumlahSukses==0){
            System.out.println("Belum ada kamar yang di booking");
        }
        else{
            for(int i=0;i<JumlahSukses;i++){
                Reservasi r=antrean[i];
                System.out.println("Kode Booking : "+r.getKode());
                System.out.println("Detail Tamu : "+r.getProfilTamu().getInfoTamu());
                System.out.println("Total harga : Rp "+r.hitungHarga());
                
                if(r instanceof LayananEksklusif){
                 LayananEksklusif fasilitas = (LayananEksklusif) r;
                    System.out.println("Fasilitas : "+fasilitas.getFasilitasTambahan());
                }
                System.out.println("========================================");
                
            }
        }
        System.out.println("Sesi Loket Diakhiri");
        input.close();
    }
    
}
