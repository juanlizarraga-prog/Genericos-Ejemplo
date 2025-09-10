/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package genericos;

/**
 *
 * @author meris
 */
public abstract class MaterialDigital {
    
    public String titulo;
    public String autor;
    public int añoPublicación;
    
    /**
     *
     * @param titulo
     * @param autor
     * @param año
     */
    public MaterialDigital(String titulo, String autor, int año) {
        this.titulo = titulo;
        this.autor = autor;
        this.añoPublicación = año;
    }
    public abstract void Showinfo();
}
