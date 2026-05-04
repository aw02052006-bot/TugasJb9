/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author VanZ
 */
public class MainManusia {
    public static void main(String[] args) {
        Manusia m;

        m = new Dosen();
        m.bernafas();
        m.makan();

        m = new Mahasiswa();
        m.bernafas();
        m.makan();
    }
}
