/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package melodias;

/**
 *
 * @author Aprendiz
 */
public class musico {
    
    public void interpreta(melodia m, instrumento i){
        for (nota n: m.getnotas()) {
            i.reproducir(n);
            }
    }
    
}
