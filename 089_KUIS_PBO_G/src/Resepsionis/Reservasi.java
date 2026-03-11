/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Resepsionis;

/**
 *
 * @author Lab Informatika
 */
public abstract class Reservasi {
    protected String Kode;
    protected ProfilTamu ProfilTamu;
    protected double LamaMenginap;
    
    public Reservasi(String Kode,ProfilTamu ProfilTamu,double LamaMenginap)throws DataTidakValidException{
        if(!Kode.startsWith("HTL")){
            throw new DataTidakValidException("Kode Harus berawalan HTL");
        }
        if(LamaMenginap <= 0){
            throw new DataTidakValidException("Menginap Sekurang kurangnya satu hari");
        }
        
        this.Kode=Kode;
        this.ProfilTamu=ProfilTamu;
        this.LamaMenginap=LamaMenginap;
    }
    
    public abstract double hitungHarga();
    
    public String getKode(){
        return Kode;
    }
    
    public ProfilTamu getProfilTamu(){
        return ProfilTamu;
    }
}
