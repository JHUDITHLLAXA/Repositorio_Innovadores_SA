/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.innovadoressa_t1;

/**
 *
 * @author jhudi
 */
public class Trabajadores_SA {
    private String nombre_completo;
    private String tipo_documento;
    private String numero_doc;
    private String regimen;
    private String fondo_pensiones;

    public String getNombre_completo() {
        return nombre_completo;
    }

    public void setNombre_completo(String nombre_completo) {
        this.nombre_completo = nombre_completo;
    }

    public String getTipo_documento() { 
        return tipo_documento;
        
    }
  
   
    public void setTipo_documento(String tipo_documento) {
        
        this.tipo_documento = tipo_documento.toUpperCase();
        System.out.println("Tipo de documento guardado: "+this.tipo_documento);
    }

    public String getNumero_doc() {
        return numero_doc;
    }

    public void setNumero_doc(String numero_doc) {
        this.numero_doc=null;
        System.out.println("El tipo de documento que ingresaste es: "+tipo_documento+" , con la longitud de : " +numero_doc.length()+" digitos ");
        if(tipo_documento.equals("DNI")&&numero_doc.length()!=8){
        System.out.println("El DNI debe tener solo 8 digitos");
        return;
        }
        if(tipo_documento.equals("RESIDENCIA TEMPORAL")&& numero_doc.length()!=11 ){
            System.out.println("El numero de residencia temporal debe tener 11 digitos");
            return;
        }
        this.numero_doc = numero_doc;
    }
    

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public String getFondo_pensiones() {
        return fondo_pensiones;
    }

    public void setFondo_pensiones(String fondo_pensiones) {
        this.fondo_pensiones = fondo_pensiones;
    }
    void VerDatosSA(){
        System.out.println("-----Su registro ha sido completado--------");
        System.out.println("se ha registrado con el nombre de: "+this.nombre_completo);
        System.out.println("Con el tipo de documento de: "+this.tipo_documento);
        System.out.println("con el numero de documento de: "+this.numero_doc);
        System.out.println("Con el regimen laboral de:"+this.regimen);
        System.out.println("Con las el fondo de pensiones de: "+this.fondo_pensiones);
    }
    
    
    
}
