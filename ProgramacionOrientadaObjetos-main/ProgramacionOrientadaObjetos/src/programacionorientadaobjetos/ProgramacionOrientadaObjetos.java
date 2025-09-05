
package programacionorientadaobjetos;

public class ProgramacionOrientadaObjetos {

    public static void main(String[] args) {
        Persona persona1 = new Persona("Karen",25);
        persona1.Saludar();
        
        Persona persona2 = new Persona("Juan");
        persona2.setEdad(30);
        persona2.Saludar();
        Estudiante estudiante1 = new Estudiante("pedro",20,1);
   estudiante1.Saludar();
        
           
    Animal animal = new Animal();
    Perro perro= new Perro();
        Gato gato= new Gato();
                       
                   animal.Hablar();
                   perro.Hablar();
                   gato.Hablar();
    }
    
}
