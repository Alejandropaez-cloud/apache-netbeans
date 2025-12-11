package modelo;

import java.time.LocalDate;

public class Animal {

   
    // ATRIBUTOS (encapsulados)
    private LocalDate fechaNacimiento;
    private String nombre;
    private String tipo;
    private String estado;
    private int peso;

    // Declaramos y aplicamos los tipos de animales que pueden ser
    private static final String[] tipo = { "gato", "perro", "lagarto", "cobaya", "periquito" };

    // Declaramos y aplicamos los estados en los que podría estar el animal
    private static final String[] estado = { "comiendo", "durmiendo", "reposando", "jugando" };

    // CONSTRCTORES.

    // Constructor (por defecto) -->  No tiene parámetros, hay valores a las variables.
    public Animal() {

        this.fechaNacimiento = LocalDate.now();     // El método LocalDate.now --> fecha actual.
        this.nombre = "Ricardo";                    // Ricardo es un tipo de nombre.
        this.peso = 1000;                           // 1kg
        this.tipo = "gato";                         // gato es un valor del array 
        this.estado = "reposando";                  // reposando es un valor del array.

    }

    

    // Constructor parametrizado. --> Si tiene parámetros, no hay variables a dichas variables.
    public Animal(LocalDate fechaNacimiento, String nombre, int peso, String Estado, String tipo) {
        
        this.fechaNacimiento = fechaNacimiento;
        this.nombre = nombre;
        this.peso = peso;
        this.estado = estado;
        this.nombre = nombre;


    }
    // Constructor copia --> Crea un objeto nuevo copiando los valores de otro objeto del mismo tipo.
    public Animal(Animal otro){

        this.fechaNacimiento = otro.fechaNacimiento;
        this.nombre = otro.nombre;
        this.tipo = otro.tipo;
        this.peso = otro.peso;
        this.estado = otro.estado;

        /*
        Ejemplo de como se usa el constructor copia:
        creamos un nuevo objeto.
        Animal a1 = new Animal("Luna", "perro", 5000)
        Animal a2 = new Animal (a1) <-- Constructor copio.
        Basicamente en el caso de arriba lo que hemos hecho a sido crear dos objetos pero 
        al segundo objeto le ponemos el mismo valor de arriba, asi estamos creando dos objetos 
        
        */

    }

}
