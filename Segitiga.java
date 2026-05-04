/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author VanZ
 */
class Segitiga {
    int sudut;

    // 1 sudut diketahui
    int totalSudut(int sudutA) {
        return 180 - sudutA;
    }

    // 2 sudut diketahui
    int totalSudut(int sudutA, int sudutB) {
        return 180 - (sudutA + sudutB);
    }

    // keliling dengan 3 sisi
    int keliling(int sisiA, int sisiB, int sisiC) {
        return sisiA + sisiB + sisiC;
    }

    // keliling segitiga siku-siku (c = √(a² + b²))
    double keliling(int sisiA, int sisiB) {
        double sisiC = Math.sqrt(Math.pow(sisiA, 2) + Math.pow(sisiB, 2));
        return sisiA + sisiB + sisiC;
    }
}