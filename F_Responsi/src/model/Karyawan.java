/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Karyawan {
    private int id;
    private String nama;
    private String divisi;
    private int nilai_target;
    private int nilai_disiplin;
    private int nilai_inovasi;
    private float nilai_akhir;
    private String status;
    
    public Karyawan(String nama, String divisi, int nilai_target, int nilai_disiplin, int nilai_inovasi){
        this.nama = nama;
        this.divisi = divisi;
        this.nilai_target = nilai_target;
        this.nilai_disiplin = nilai_disiplin;
        this.nilai_inovasi = nilai_inovasi;
        calculateResult();
    }   

    public Karyawan() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    public void calculateResult(){
        this.nilai_akhir = (float) (nilai_target*0.50  + nilai_disiplin*0.30 + nilai_inovasi*0.20 );
        this.status = (this.nilai_akhir >= 85) ? "PROMOSI" : "TETAP";
    }
    
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    
    public String getNama() {return nama;}
    public void setNama(String nama){this.nama = nama;}
    
    public String getDivisi() {return divisi;}
    public void setDivisi(String divisi){this.divisi = divisi;}
    
    public int getNilai_target() {return nilai_target;}
    public void setNilai_target(int Nilai_target){
        this.nilai_target = nilai_target; calculateResult();}
    
    public int getNilai_disiplin() {return nilai_disiplin;}
    public void setNilai_disiplin(int Nilai_disiplin){
        this.nilai_disiplin = nilai_disiplin; calculateResult();}
    
    public int getNilai_inovasi() {return nilai_inovasi;}
    public void setNilai_inovasi(int Nilai_inovasi){
        this.nilai_inovasi = nilai_inovasi; calculateResult();}

    public float getNilai_akhir(){return nilai_akhir;}
    public void setNilai_akhir(float Nilai_akhir){
        this.nilai_akhir = nilai_akhir;}
    
    public String getStatus() {return status;}
    public void setStatus(String status){this.status = status;}
}
