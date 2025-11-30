/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author giorg
 */
public class Classe {
    private Persona[] persona;
    private int dimL;

    public Classe( int dimF) {
        this.dimL = dimL;
        persona = new Persona[dimF];
        dimL=0;
    }
    
    public String aggiungiPersona(Persona p){
        String ris="";
        if(dimL<persona.length){
            persona[dimL]=p;
            dimL++;
            ris="Inserimento riuscito";
        }
        else{
            ris="Inserimento NON riuscito: Troppe persone sono in questa classe";
        }
        return ris;
    }
    
    public int contaStud(){
        int numS=0;
        for(int i=0; i< dimL; i++){
            if(persona[i] instanceof Studente){
                numS++;
            }
        }
        return numS;
    }
    
    public int contaDoc(){
        int numD=0;
        for(int i=0; i< dimL; i++){
            if(persona[i] instanceof Docente){
                numD++;
            }
        }
        return numD;
    }
    
    public String stampaMaggioreSette(){
        String ris="";
        int numS=contaStud();
        for(int i=0; i<numS;i++){
            if(persona[i] instanceof Studente){
               Studente s= (Studente) persona[i]; //Casting
               if(s.getMediaVoti()>=7.0){
                   ris+= "Nome: "+s.getNome()+"  Cognome: "+s.getCognome()+"  Media Voti: "+s.getMediaVoti()+"\n";
               }
            }
        }
        return ris;
    }
    
    public String stampaMateria(String m){
       String txt = "";
       for(int i = 0; i<dimL; i++){
           if(persona[i] instanceof Docente){
               Docente d = (Docente) persona[i];
                if(d.getMateriaInsegnata().equals(m) ){
                   txt+= "Il docente: "+ d.getNome()+ " "+ d.getCognome()
                           + "Fa: "+ d.getMateriaInsegnata();
               }
           }
       }
       return txt;
    }

    public String stampaClasse() {
        String txt="";
        for(int i = 0; i<dimL; i++){
            txt+=persona[i];
        }
        return txt;
    }
    
    
     
     
    
    
    
    
    

    
    
}
