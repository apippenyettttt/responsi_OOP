/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.Karyawan;
import java.util.List;

public interface KaryawanDAO {

    void addKaryawan(Karyawan karyawan) throws Exception;
    List<Karyawan> getAllKaryawan()throws Exception;
    void updateKaryawan(Karyawan karyawan) throws Exception;
    void deleteKaryawan(int id) throws Exception;
}
