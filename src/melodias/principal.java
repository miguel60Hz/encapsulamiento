/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package melodias;

/**
 *
 * @author Aprendiz
 */
public class principal {


    public static void main(String[] args) {
        
        nota[] lista = { new nota("Do"), new nota("Re"), new nota("Mi") };
        melodia miArtista = new melodia(lista);
        
        musico artista = new musico();
        instrumento miPiano = new piano();
        instrumento miTrompeta = new trompeta();
       
        artista.interpreta(miArtista, miPiano);
        artista.interpreta(miArtista, miTrompeta);
    }
}