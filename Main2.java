/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bangundatar2;

/**
 *
 * @author ASUS
 */
public class Main2 {
    public static void main(String [] argv){
        segiTigaSamaKaki2 stsk = new segiTigaSamaKaki2();
        stsk.alas = 10;
        stsk.tinggi = 4;
        
        
        stsk.hitungKeliling();
        stsk.hitungLuas();
        
        System.out.println("Luas STSK = "+stsk.luas);
        System.out.println("Keliling STSK = "+stsk.keliling);
        
    }
}
