/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package melodias;

/**
 *
 * @author Aprendiz
 */
public class piano extends instrumento {
    
    @Override
    public void reproducir(nota n) {
        
    System.out.println("Sonido de piano: " + n.getnombre());
    
    }
    
}
