/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bangundatar2;

/**
 *
 * @author ASUS
 */
public class SegiEmpat2 extends bangunDatar2{
    public int panjang, lebar;
    
    @Override
    public void hitungLuas(){
         this.luas = panjang * lebar;
    
    }
    @Override
    public void hitungKeliling(){
        this.keliling = (2*panjang) + 2*lebar;
        
    }
    
}
