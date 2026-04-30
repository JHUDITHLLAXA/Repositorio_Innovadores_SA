/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.innovadoressa_t1;

import java.util.ArrayList;

/**
 *
 * @author jhudi
 */
public class Tabajadores_Controlador {
    
    ArrayList<Trabajadores_SA> rda = new ArrayList();
    public void AgregarTrabajadores (Trabajadores_SA Regist_T){
        rda.add(Regist_T);
    }
    public void Listar_T(){
        for(int i=0 ; i<rda.size(); i++){
            rda.get(i).VerDatosSA();
        }
        
    }
    
}
