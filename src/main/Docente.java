/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author giorg
 */
public class Docente extends Persona {
    private String materiaInsegnata;
    
    public Docente(String nome,String cognome,int eta,String materiaInsegnata){
        this.materiaInsegnata= materiaInsegnata;
        super(nome,cognome,eta);
    }

    public String getMateriaInsegnata() {
        return materiaInsegnata;
    }

    @Override
    public String toString() {
        return "DOCENTE: Nome: "+nome+"  Cognome: "+cognome+"  Materia Insegnata : "+materiaInsegnata+"\n";
    }
    
    
}
