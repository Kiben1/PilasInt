/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pilas;

/**
 *
 * @author estudiante
 */
public class Pila {
    int[] P;
    int tope;
    int max;

   
    public Pila(int capacidad) {
        this.max = capacidad;
        this.P = new int[capacidad];
        this.tope = -1;
    }

  
    public boolean esVacia() {
        return tope == -1;
    }


    public boolean esLLena() {
        return tope + 1 == max;
    }

  
    public void adipila(int dato) {
        if (esLLena()) {
            System.out.println("Pila Llena");
        } else {
            tope = tope + 1;
            P[tope] = dato;
        }
    }

    
    public int elipila() {
        int dato = 0;
        if (esVacia()) {
            System.out.println("Pila Vacía");
        } else {
            dato = P[tope];
            tope = tope - 1;
        }
        return dato;
    }

   
    public void mostrarPila() {
        if (esVacia()) {
            System.out.println("Pila Vacía");
        } else {
            Pila paux = new Pila(max);
            
          
            while (!esVacia()) {
                int dato = elipila();
                System.out.println(dato);
                paux.adipila(dato);
            }
            vaciarPila(paux);
        }
    }
    
    public void vaciarPila(Pila aux){
        while(!aux.esVacia()){
             int dato = aux.elipila();
             adipila(dato);
        }
    }


}
