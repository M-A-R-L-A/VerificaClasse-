/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author giorg
 */
public class Studente extends Persona {
    private double mediaVoti;

    public Studente(String nome,String cognome,int eta,double mediaVoti) {
        super(nome,cognome,eta);
        this.mediaVoti = mediaVoti;
    }

    public double getMediaVoti() {
        return mediaVoti;
    }

    @Override
    public String toString() {
        return "STUDENTE: Nome: "+nome+"  Cognome: "+cognome+"  Media Voti: "+mediaVoti+"\n";
    }
    
    
    
    
}
