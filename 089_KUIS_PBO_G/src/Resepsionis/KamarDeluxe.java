/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Resepsionis;

/**
 *
 * @author Lab Informatika
 */
public class KamarDeluxe extends Reservasi {
    public KamarDeluxe(String Kode,ProfilTamu ProfilTamu,double LamaMenginap)throws DataTidakValidException{
        super(Kode, ProfilTamu, LamaMenginap);
    }
    
    @Override
    public double hitungHarga(){
        return LamaMenginap*700000;
    }
    
    public String getFasilitasTambahan(){
        return "Sarapan Prasmanan";
    }
}
