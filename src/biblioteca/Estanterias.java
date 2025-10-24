
package biblioteca;

import java.util.ArrayList;
import java.util.List;


 
public class Estanterias {

    // arraylist
   private int codigo;
    private List<Libros>compartimentos= new ArrayList<Libros>();
    public Estanterias(int codigo){
    this.codigo=codigo;
    this.compartimentos=compartimentos;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public List<Libros> getCompartimentos() {
        return compartimentos;
    }

    public void setCompartimentos(List<Libros> compartimentos) {
        this.compartimentos = compartimentos;
    }
    
    //metodo para agregar libros 
    public boolean agregarLibros(Libros libro){
    return compartimentos.add(libro);
    }
    //metodo para buscar un libro(codigo) con for each
    
    public Libros buscarEstanteria(int codigo){
    
    for(Libros libro:compartimentos){
    if(libro!=null){
    return libro;
    }
    }
    return null;
    }
    //metodo de listar compartimentos
    
    public List<Libros>listarCompartimentos(){
    return compartimentos;
    }
    
    
}
