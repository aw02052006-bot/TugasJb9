/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author VanZ
 */
public class MainSegitiga {
    public static void main(String[] args) {
        Segitiga s = new Segitiga();

        System.out.println("Sudut sisa (1 sudut): " + s.totalSudut(60));
        System.out.println("Sudut sisa (2 sudut): " + s.totalSudut(60, 50));
        System.out.println("Keliling (3 sisi): " + s.keliling(3, 4, 5));
        System.out.println("Keliling (siku-siku): " + s.keliling(3, 4));
    }
}
