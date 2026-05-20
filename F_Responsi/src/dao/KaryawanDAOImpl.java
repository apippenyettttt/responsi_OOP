/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.Karyawan;
import model.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KaryawanDAOImpl implements KaryawanDAO{
    
    @Override
    public void addKaryawan(Karyawan karyawan) throws Exception{
        String sql = "INSERT INTO evaluasi(nama, divisi, nilai_disiplin, nilai_target, nilai_inovasi, nilai_score, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try(Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setString(1, karyawan.getNama());
            pstmt.setString(2, karyawan.getDivisi());
            pstmt.setInt(3, karyawan.getNilai_disiplin());
            pstmt.setInt(4, karyawan.getNilai_target());
            pstmt.setInt(5, karyawan.getNilai_inovasi());
            pstmt.setFloat(6, karyawan.getNilai_akhir());
            pstmt.setString(7, karyawan.getStatus());
            
            pstmt.executeUpdate();
           
        }catch (SQLException e){
            throw new Exception("Gagal Menyimpan data ke Database: " + e.getMessage());
        }
    }
    @Override
    public List<Karyawan> getAllKaryawan() throws Exception{
        List<Karyawan> list = new ArrayList<>();
        String sql = "SELECT * FROM evaluasi ORDER BY id DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)){
            
            while (rs.next()){
                Karyawan k = new Karyawan(); 
                k.setId(rs.getInt("id"));
                k.setNama(rs.getString("nama"));
                k.setDivisi(rs.getString("divisi"));
                k.setNilai_disiplin(rs.getInt("nilai_target"));
                k.setNilai_target(rs.getInt("nilai_disiplin"));
                k.setNilai_inovasi(rs.getInt("nilai_inovasi"));
                k.setNilai_akhir(rs.getFloat("nilsi_akhir"));
                k.setStatus(rs.getString("status"));
                list.add(k);
            }
        }catch (SQLException e){
            throw new Exception("Gagal mengambi data dari database: " + e.getMessage());
        }
        return list;
    }
    
    @Override
    public void updateKaryawan(Karyawan karyawan) throws Exception{
        String sql = "UPDATE recruit SET nama=?, divisi=?, nilai_target=?, nilai_disiplin=?, nilai_inovasi=?, nilai_akhir=?, status=? WHERE id=?";
        
        
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setString(1, karyawan.getNama());
            pstmt.setString(2, karyawan.getDivisi());
            pstmt.setInt(3, karyawan.getNilai_disiplin());
            pstmt.setInt(4, karyawan.getNilai_target());
            pstmt.setInt(5, karyawan.getNilai_inovasi());
            pstmt.setFloat(6, karyawan.getNilai_akhir());
            pstmt.setString(7, karyawan.getStatus());
            pstmt.setInt(8, karyawan.getId());
            
            pstmt.executeUpdate();
        }catch (SQLException e){
            throw new Exception("Gagal memperbarui data " + e.getMessage());
    }
}
    
    @Override
    public void deleteKaryawan(int id) throws Exception {
        String sql = "DELETE FROM recruit WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setInt(1, id);
                pstmt.executeUpdate();
        }catch (SQLException e){
            throw new Exception("Gagal Menghapus data " + e.getMessage());
        }
    }
}