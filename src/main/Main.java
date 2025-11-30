/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

/**
 *
 * @author giorg
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Studente s1 = new Studente("Marco", "Capelletti", 16, 6.7);
        Studente s2 = new Studente("Luca", "Ravani", 17, 8.9);
        Studente s3 = new Studente("Pier", "Marinelli", 18, 7.3);
        
        Docente d1 = new Docente("Marco", "Stenico", 31, "Informatica");
        Docente d2 = new Docente("Lucia", "Garivatti", 29, "Lettere");
        Docente d3 = new Docente("Aurora", "Anzalone", 56, "Matematica");
        
        Classe c = new Classe(7);
        c.aggiungiPersona(s1);
        c.aggiungiPersona(s2);
        c.aggiungiPersona(s3);
        c.aggiungiPersona(d1);
        c.aggiungiPersona(d2);
        c.aggiungiPersona(d3);
        System.out.println(c.stampaClasse());
        System.out.println(c.contaStud());
        System.out.println(c.stampaMateria("Lettere"));
        System.out.println(c.stampaMaggioreSette());
        
    }
    
}
