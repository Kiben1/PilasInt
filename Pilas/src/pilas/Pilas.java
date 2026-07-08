/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pilas;

import java.util.Scanner;

/**
 *
 * @author estudiante
 */
public class Pilas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //eliminar dato x
        //modificar x
        Pila P = new Pila(5);
        Pila b = new Pila(5);
        P.adipila(10);
        P.adipila(20);
        P.adipila(30);
        P.adipila(40);
        P.adipila(50);
        
        modificarDato(P, 50, 23);
        System.out.println("Mostrando pila:");
        P.mostrarPila();
        
        
    }
    public static void adicionelemento(Pila p, int elemento){
        Scanner lee=new Scanner(System.in);
        Pila paux=new Pila(p.max);
        boolean sw=false;
        System.out.println("Adicion elemento");
        while(!p.esVacia()){
            int dato=p.elipila();
            if(dato==elemento){
                System.out.println("escriba dato agregar");
                int x=lee.nextInt();
                paux.adipila(x);
                sw=true;
            }
            paux.adipila(dato);
        }
        p.vaciarPila(paux);
        if(!sw)
            System.out.println("dato no encontrado");
    }
    
    
    public static void eliminarDato(Pila p, int x) {
        if (p.esVacia()) {
            System.out.println("Pila Vacía");
            return;
        }

        Pila paux = new Pila(p.max);
        boolean encontrado = false;
        while (!p.esVacia()) {
            int dato = p.elipila();
            if (dato == x && !encontrado) {
                encontrado = true;
                System.out.println("Eliminando dato: " + dato);
            } else {
                paux.adipila(dato);
            }
        }

        while (!paux.esVacia()) {
            int dato = paux.elipila();
            p.adipila(dato);
        }

        if (!encontrado) {
            System.out.println("El dato " + x + " no se encontró en la pila");
        }
    }
    
    public static void modificarDato(Pila p,int datoBuscar, int nuevoDato) {
        if (p.esVacia()) {
            System.out.println("Pila Vacía");
            return;
        }
        Pila paux = new Pila(p.max);
        boolean encontrado = false;
        while (!p.esVacia()) {
            int dato = p.elipila();
            if (dato == datoBuscar && !encontrado) {
                encontrado = true;
                System.out.println("Modificando dato: " + dato + " -> " + nuevoDato);
                paux.adipila(nuevoDato);
            } else {
                paux.adipila(dato);
            }
        }

        while (!paux.esVacia()) {
            int dato = paux.elipila();
            p.adipila(dato);
        }

        if (!encontrado) {
            System.out.println("El dato " + datoBuscar + " no se encontró en la pila");
        }
    }
    
}
