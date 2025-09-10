/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package genericos;

/**
 *
 * @author meris
 */
public class LibroDigital extends MaterialDigital {
    
    
    
    public LibroDigital (String titulo, String autor, int año) {
       super(titulo, autor, año);

    }

    @Override
    public void Showinfo() {
        System.out.println("Titulo: " + this.titulo + "Autor: " + this.autor + "Año de publicación: " + this.añoPublicación);
    }
}
