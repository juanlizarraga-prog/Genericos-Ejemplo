/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package genericos;

/**
 *
 * @author meris
 */
public class revista extends MaterialDigital {

    public revista(String titulo, String autor, int añoPublicacion, String fotografo) {
        super(titulo, autor, añoPublicacion);
        this.fotografo = fotografo;
    }
    public String fotografo;

    @Override
    public void Showinfo() {
        System.out.println("Titulo: " + this.titulo + "Año de publicacion: " + this.añoPublicación + "fotografo: " + this.fotografo);
    }
    
    
    
}
