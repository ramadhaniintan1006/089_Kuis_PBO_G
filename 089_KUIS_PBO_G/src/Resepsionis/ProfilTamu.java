/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Resepsionis;

/**
 *
 * @author Lab Informatika
 */
public class ProfilTamu {
    private double nik;
    private String nama;
    private double no;
    
    public ProfilTamu(double nik,String nama,double no){
        this.nik=nik;
        this.nama=nama;
        this.no=no;
    }
    
    public String getInfoTamu(){
        return nik+" "+nama+" "+"( "+no+" )";
    }
}
