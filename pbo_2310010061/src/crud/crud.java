/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package crud;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.Map;
import java.util.HashMap;


/**
 *
 * @author ASUS
 */
public class crud {
    private String database         = "pbo_2310010061";
    private String username         = "root";
    private String password         = "";
    private String url              = "jdbc:mysql://localhost/"+ database;
    public Connection koneksi_db;
    public String var_nama, var_golongan, var_pangkat, var_nip, var_password, var_golongan_id, var_jumlah, var_harga, var_keterangan, var_kategori_id, var_judul, var_konten = null;
    public boolean validasi = false;
    
    public  crud(){
        try {
            Driver driverkoneksi = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverkoneksi);
            koneksi_db = DriverManager.getConnection(url, username, password);
            System.out.println("Berhasil terkoneksi");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Koneksi Gagal : " + e.getMessage());
        }
    }
    
    public void loadData(JTable table, String sql){
//        , Map<String, String> headerMap
        try {
            Statement perintah = koneksi_db.createStatement();
            ResultSet ds = perintah.executeQuery(sql);
            ResultSetMetaData data = ds.getMetaData();
            int kolom = data.getColumnCount();
            DefaultTableModel model = new DefaultTableModel();
            
            for(int i=1; i <= kolom; i++){
                model.addColumn(data.getColumnName(i));
            }

//            for(int i=1; i <= kolom; i++){
//                String namaKolom = data.getColumnName(i);
//                if(headerMap.containsKey(namaKolom)){
//                    model.addColumn(data.getColumnName(i));
//                }else{
//                    model.addColumn(namaKolom);
//                }
//                
//            }
            
            model.getDataVector().clear();
            model.fireTableDataChanged();
            while(ds.next()){
                Object[] baris = new Object[kolom];
                for(int j = 1; j <= kolom; j++){
                    baris[j-1] = ds.getObject(j);
                }
                model.addRow(baris);
            }
            table.setModel(model);         
        } catch (Exception e) {
        }
    }
    
    
    public void simpanKategori(int id, String nama){
        try {
            String checkPrimary = "SELECT * FROM kategori WHERE id = '"+id+"'";
            Statement checkData = koneksi_db.createStatement();
            ResultSet data = checkData.executeQuery(checkPrimary);
            if (data.next()){
                String isi = 
                        "\n ID Kategori :"+data.getInt("id")+
                        "\n Nama        :"+data.getString("nama");
                JOptionPane.showMessageDialog(null, "ID Kategori sudah terdaftar"+isi);
                
                this.validasi = true;
                this.var_nama = data.getString("Nama");
            }else{
                String sql = "INSERT INTO kategori VALUES ('"+id+"', '"+nama+"')";
                Statement perintah = koneksi_db.createStatement();
                perintah.execute(sql);
                JOptionPane.showMessageDialog(null, "Berhasil disimpan");
                
                this.validasi = false;
                this.var_nama = null;
                
            }
        } catch (SQLException e) {
            
        }
    }
    
    public void ubahKategori(int id, String nama){
        try {
            String sqlUbah = "UPDATE kategori SET nama = '"+nama+"' WHERE id = '"+id+"'";
            Statement ubah = koneksi_db.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusKategori(int id){
        try {
            String sqlHapus = "DELETE FROM kategori WHERE id = '"+id+"'";
            Statement hapus = koneksi_db.createStatement();
            hapus.execute(sqlHapus);
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void simpanGolongan(int id, String golongan, String pangkat){
        try {
            String checkPrimary = "SELECT * FROM golongan WHERE id = '"+id+"'";
            Statement checkData = koneksi_db.createStatement();
            ResultSet data = checkData.executeQuery(checkPrimary);
            if (data.next()){
                String isi = 
                        "\n ID Golongan     :"+data.getInt("id")+
                        "\n Nama Golongan   :"+data.getString("golongan")+
                        "\n Nama Pangkat   :"+data.getString("pangkat");

                JOptionPane.showMessageDialog(null, "ID Golongan sudah terdaftar"+isi);
                
                this.validasi    = true;
                this.var_golongan= data.getString("Golongan");
                this.var_pangkat = data.getString("Pangkat");
            }else{
                String sql = "INSERT INTO golongan VALUES ('"+id+"', '"+golongan+"', '"+pangkat+"')";
                Statement perintah = koneksi_db.createStatement();
                perintah.execute(sql);
               
                JOptionPane.showMessageDialog(null, "Berhasil disimpan");
                
                this.validasi = false;
                this.var_golongan= null;
                this.var_pangkat = null;
            }
        } catch (Exception e) {
        }
    }
    
    public void ubahGolongan(int id, String golongan, String pangkat){
        try {
            String sqlUbah = "UPDATE golongan SET golongan = '"+golongan+"', pangkat = '"+pangkat+"' WHERE id = '"+id+"'";
            Statement ubah = koneksi_db.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusGolongan(int id){
        try {
            String sqlHapus = "DELETE FROM golongan WHERE id = '"+id+"'";
            Statement hapus = koneksi_db.createStatement();
            hapus.execute(sqlHapus);
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void simpanPengguna(int id, String nip, String nama, int golongan_id, String password){
        try {
            String checkPrimary = "SELECT * FROM user WHERE id = '"+id+"'";
            Statement checkData = koneksi_db.createStatement();
            ResultSet data = checkData.executeQuery(checkPrimary);
            if (data.next()){
                String isi = 
                        "\n ID Pengguna     :"+data.getInt("id")+
                        "\n NIP             :"+data.getString("nip")+
                        "\n Nama            :"+data.getString("nama")+
                        "\n Golongan        :"+data.getString("golongan_id")+
                        "\n Password        :"+data.getString("password");

                JOptionPane.showMessageDialog(null, "ID Pengguna sudah terdaftar"+isi);
                
                this.validasi    = true;
                this.var_nip     = data.getString("NIP");
                this.var_nama    = data.getString("Nama");
                this.var_golongan_id    = data.getString("Golongan");
                this.var_password       = data.getString("Password");

            }else{
                String sql = "INSERT INTO user VALUES ('"+id+"', '"+nip+"', '"+nama+"', '"+golongan_id+"', '"+password+"')";
                Statement perintah = koneksi_db.createStatement();
                perintah.execute(sql);
               
                JOptionPane.showMessageDialog(null, "Berhasil disimpan");
                
                this.validasi    = false;
                this.var_nip     = null;
                this.var_nama    = null;
                this.var_golongan_id    = null;
                this.var_password       = null;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void ubahPengguna(int id, String nip, String nama, int golongan_id, String password){
        try {
            String sqlUbah = "UPDATE user SET nip = '"+nip+"', nama = '"+nama+"', golongan_id = '"+golongan_id+"', password = '"+password+"' WHERE id = '"+id+"'";
            Statement ubah = koneksi_db.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusPengguna(int id){
        try {
            String sqlHapus = "DELETE FROM user WHERE id = '"+id+"'";
            Statement hapus = koneksi_db.createStatement();
            hapus.execute(sqlHapus);
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void simpanAset(int id, String nama, int jumlah, float harga,int kategori_id){
        try {
            String checkPrimary = "SELECT * FROM aset WHERE id = '"+id+"'";
            Statement checkData = koneksi_db.createStatement();
            ResultSet data = checkData.executeQuery(checkPrimary);
            if (data.next()){
                String isi = 
                        "\n ID Pengguna     :"+data.getInt("id")+
                        "\n Nama            :"+data.getString("nama")+
                        "\n Jumlah          :"+data.getString("jumlah")+
                        "\n Harga           :"+data.getString("harga")+
                        "\n Kategori        :"+data.getString("kategori_id");

                JOptionPane.showMessageDialog(null, "ID Aset sudah terdaftar"+isi);
                
                this.validasi    = true;
                this.var_nama    = null;
                this.var_jumlah  = null;
                this.var_harga   = null;
                this.var_kategori_id    = null;

            }else{
                String sql = "INSERT INTO aset VALUES ('"+id+"', '"+nama+"', '"+jumlah+"', '"+harga+"','"+kategori_id+"')";
                Statement perintah = koneksi_db.createStatement();
                perintah.execute(sql);
               
                JOptionPane.showMessageDialog(null, "Berhasil disimpan");
                
                this.validasi    = false;
                this.var_nama    = data.getString("nama");
                this.var_jumlah  = data.getString("jumlah");
                this.var_harga   = data.getString("harga");
                this.var_keterangan  = data.getString("keterangan");
                this.var_kategori_id    = data.getString("kategori");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void ubahAset(int id, String nama, int jumlah, float harga,  int kategori_id){
        try {
            String sqlUbah = "UPDATE aset SET  nama = '"+nama+"',  jumlah = '"+jumlah+"',  harga = '"+harga+"', kategori_id = '"+kategori_id+"' WHERE id = '"+id+"'";
            Statement ubah = koneksi_db.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusAset(int id){
        try {
            String sqlHapus = "DELETE FROM aset WHERE id = '"+id+"'";
            Statement hapus = koneksi_db.createStatement();
            hapus.execute(sqlHapus);
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void  simpanPengumuman(int id, String judul, String konten){
        try {
            String checkPrimary = "SELECT * FROM aset WHERE id = '"+id+"'";
            Statement checkData = koneksi_db.createStatement();
            ResultSet data = checkData.executeQuery(checkPrimary);
            if (data.next()){
                String isi = 
                        "\n ID Pengumuma    :"+data.getInt("id")+
                        "\n Judul           :"+data.getString("judul")+
                        "\n Konten          :"+data.getString("konten");
                        

                JOptionPane.showMessageDialog(null, "ID Pengumuman sudah terdaftar"+isi);
                this.validasi    = false;
                this.var_judul    = data.getString("judul");
                this.var_konten  = data.getString("konten");
               

            }else{
                String sql = "INSERT INTO pengumuman(id, judul, konten) VALUES ('"+id+"', '"+judul+"', '"+konten+"' )";
                Statement perintah = koneksi_db.createStatement();
                perintah.execute(sql);
               
                JOptionPane.showMessageDialog(null, "Berhasil disimpan");
                this.validasi    = true;
                this.var_judul    = null;
                this.var_konten  = null;
        
                

            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void ubahPengumuman(int id, String judul, String konten){
        try {
            String sqlUbah = "UPDATE pengumuman SET  judul = '"+judul+"',  konten = '"+konten+"' WHERE id = '"+id+"'";
            Statement ubah = koneksi_db.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusPengumuman(int id){
        try {
            String sqlHapus = "DELETE FROM pengumuman WHERE id = '"+id+"'";
            Statement hapus = koneksi_db.createStatement();
            hapus.execute(sqlHapus);
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
