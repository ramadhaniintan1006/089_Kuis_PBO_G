/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Resepsionis;

/**
 *
 * @author Lab Informatika
 */
public class KamarSuite extends Reservasi{
    public KamarSuite(String Kode,ProfilTamu ProfilTamu,double LamaMenginap)throws DataTidakValidException{
        super(Kode, ProfilTamu, LamaMenginap);
    }
    
    @Override
    public double hitungHarga(){
        return LamaMenginap*1000000;
    }
    
    public String getFasilitasTambahan(){
        return "Sarapan Prasmanan & Akses Kolam Renang VIP";
    }
}
