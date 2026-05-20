/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import dao.KaryawanDAO;
import dao.KaryawanDAOImpl;
import model.Karyawan;
import java.util.List;

public class KaryawanController {
    private final KaryawanDAO karyawanDAO = new KaryawanDAOImpl();
    
    public void addKaryawan(Karyawan k) throws Exception{
        validate(k);
        karyawanDAO.addKaryawan(k);
    }
    public List<Karyawan> getAllKaryawan() throws Exception{
        return KaryawanDAO.getAllKaryawan;
    }
    public void updateKaryawan(Karyawan k) throws Exception{
        validate(k);
        karyawanDAO.updateKaryawan(k);
    }
    public void deleteKaryawan(int id) throws Exception{
        if(k.getNama()== null || k.getNama().trim().isEmpty()){
            throw new Exception("Nama tidak boeh kosong!");
        }
        if(k.getTarget()<0 || k.getTarget()>100 || k.getDisiplin()<0 || k.getDisiplin()>100 || k.getInovasi()<0 || k.getInovasi()>100){
            throw new Exception("Nilai harus berada pada rentang angka 0-100!");
        }
    }

    private void validate(Karyawan k) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
