
package genericos;


public class Genericos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        System.out.println("Hello world");
        
        Inventario<MaterialDigital> inventario = new Inventario<>();
        
        revista rev = new revista("muy interesante", "pepe madero", 2025, "chinofotos");
        LibroDigital lib = new LibroDigital("Eleonor y Park", "Rainbow Rowell", 2014);
        
        inventario.Agregar(rev);
        inventario.Agregar(lib);
        
    }
    
}
