/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bangundatar2;

/**
 *
 * @author ASUS
 */
public class Lingkaran extends bangunDatar2 {
    public int jariJari;
    
    @Override 
    public void hitungLuas(){
        this.luas = Math.PI*jariJari;
    }
    
    @Override
    public void hitungKeliling(){
         this.keliling =  2*Math.PI*jariJari;
    }    
    
}
